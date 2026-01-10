package com.example.demo.domain;

import com.example.demo.domain.enums.PartOfSpeech;
import com.example.demo.domain.shared.BaseEntity;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Meaning extends BaseEntity {

    @ManyToOne
    @JoinColumn(name = "word_id")
    @JsonBackReference
    private Word word;

    @Enumerated(EnumType.STRING)
    private PartOfSpeech partOfSpeech;
    private String senseLabel;
    private String arabic;
    private int difficultyStage;
    @Column(columnDefinition = "TEXT")
    private String exampleSentence;

    private String tag;
    private String phoneticIpa;
    private String audioUrl;
    private String visualAidUrl;
    @Column(columnDefinition = "TEXT")
    private String commonMistakes;
}
