package uz.brogrammers.dictionary_api.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uz.brogrammers.dictionary_api.entity.Word;
import uz.brogrammers.dictionary_api.service.WordService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/words")
public class WordController {

    private final WordService wordService;

    @GetMapping("/all")
    public ResponseEntity<List<Word>> getAll() {
        List<Word> wordslist = wordService.getAll();
        return ResponseEntity.ok(wordslist);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Word> getWordById(@PathVariable("id") Long id) {
        Word word = wordService.getById(id);
        return ResponseEntity.ok(word);
    }

    @GetMapping
    @Valid
    public ResponseEntity<Word> findWord(@RequestParam String english) {
        Word fidingWord = wordService.findByEnglish(english);
        return ResponseEntity.ok(fidingWord);
    }

    @PostMapping
    @Valid
    public ResponseEntity<Word> createWord(@RequestBody Word word) {
        Word savedWord = wordService.create(word);
        return new ResponseEntity<>(savedWord, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Word> updateWord(@PathVariable("id") Long id, @RequestBody Word word) {
        Word updatedWord = wordService.update(id, word);
        return ResponseEntity.ok(updatedWord);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWord(@PathVariable Long id) {
        wordService.delete(id);
        return ResponseEntity.noContent().build();
    }
}