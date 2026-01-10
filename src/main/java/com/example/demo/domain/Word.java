package com.example.demo.domain;

import com.example.demo.domain.shared.BaseEntity;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import lombok.extern.jackson.Jacksonized;
import tools.jackson.databind.annotation.JsonDeserialize;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Word extends BaseEntity {
    @Column(nullable = false, unique = true, length = 50)
//    @NotBlank
    private String word;
    @Column(nullable = false, unique = true, length = 50)
    private String normalizedWord;
    @OneToMany(mappedBy = "word", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<Meaning> meanings = new ArrayList<>();

    @PrePersist
    @PreUpdate
    protected void normalize() {
        this.normalizedWord = this.word.toLowerCase();
    }
}
