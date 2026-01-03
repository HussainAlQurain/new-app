package com.example.demo.domain;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Meaning {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "word_id")
    @JsonBackReference
    private Word word;

    private String partOfSpeech;
    private String senseLabel;
    private String arabic;
    private Short difficultyStage;
    @Column(columnDefinition = "TEXT")
    private String exampleSentence;

    private String tag;
    private String phoneticIpa;
    private String audioUrl;
    private String visualAidUrl;
    @Column(columnDefinition = "TEXT")
    private String commonMistakes;
}
