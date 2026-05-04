package uz.brogrammers.dictionary_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uz.brogrammers.dictionary_api.entity.Word;

import java.util.Optional;

@Repository
public interface WordRepository extends JpaRepository<Word, Long> {

    Boolean existsByEnglishIgnoreCase(String english);

    Optional<Word> findByEnglishIgnoreCase(String english);
}
