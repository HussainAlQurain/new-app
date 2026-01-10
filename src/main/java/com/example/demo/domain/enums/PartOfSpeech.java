package com.example.demo.domain.enums;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum PartOfSpeech {
    NOUN, PRONOUN, ADJECTIVE, ADVERB, VERB, PREPOSITION, CONJUNCTION, INTERJECTION, PHRASAL_VERB, IDIOM, OTHER;

    @JsonCreator
    public static PartOfSpeech fromString(String text) {
        if (text == null) return null;
        try
        {
            return valueOf(text.trim().toUpperCase());
        } catch (IllegalArgumentException e)
        {
            throw new IllegalArgumentException("Invalid part of speech: " + text);
        }
    }
}
