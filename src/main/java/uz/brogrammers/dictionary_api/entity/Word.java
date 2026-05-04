package uz.brogrammers.dictionary_api.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import uz.brogrammers.dictionary_api.emum.LanguageLevel;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "words")
public class Word {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "english_word", unique = true, nullable = false)
    private String english;

    @Column(name = "russian_word", nullable = false)
    private String russian;

    @Column(name = "english_example", length = 500)
    private String englishExample;
    @Column(name = "russian_example", length = 500)
    private String russianExample;

    @Enumerated(EnumType.STRING)
    private LanguageLevel level;
}
