package uz.brogrammers.dictionary_api.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uz.brogrammers.dictionary_api.entity.Word;
import uz.brogrammers.dictionary_api.repository.WordRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WordService {
    private final WordRepository wordRepository;

    public List<Word> getAll() {
        return wordRepository.findAll();
    }

    public Word getById(Long id) {
        return wordRepository.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
    }

    public Word create(Word word) {
        if (!wordRepository.existsByEnglishIgnoreCase(word.getEnglish())) {
            return wordRepository.save(word);
        } else {
            throw new RuntimeException(word.getEnglish() + " is already exists");
        }
    }

    @Transactional
    public Word update(Long id, Word word) {
        Word findWord = wordRepository.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
        if (word.getEnglish() != null && !word.getEnglish().isBlank()) {
            findWord.setEnglish(word.getEnglish());
        }
        if (word.getRussian() != null && !word.getRussian().isBlank()) {
            findWord.setRussian(word.getRussian());
        }
        if (word.getEnglishExample() != null && !word.getEnglishExample().isBlank()) {
            findWord.setEnglishExample(word.getEnglishExample());
        }
        if (word.getRussianExample() != null && !word.getRussianExample().isBlank()) {
            findWord.setRussianExample(word.getRussianExample());
        }
        if (word.getLevel() != null) {
            findWord.setLevel(word.getLevel());
        }
        return wordRepository.save(findWord);
    }

    public void delete(Long id) {
        wordRepository.deleteById(id);
    }

    public Word findByEnglish(String english) {
        return wordRepository.findByEnglishIgnoreCase(english).orElseThrow(() -> new RuntimeException("Not found"));
    }
}
