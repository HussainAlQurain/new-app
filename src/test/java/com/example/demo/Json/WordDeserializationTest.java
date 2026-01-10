package com.example.demo.Json;

import com.example.demo.domain.Word;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import tools.jackson.databind.ObjectMapper;

@SpringBootTest
public class WordDeserializationTest {

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testJsonDeserialization() throws Exception {
        String json = "{\"word\":\"example\",\"normalizedWord\":\"example\"}";
        Word word = objectMapper.readValue(json, Word.class);
        System.out.println("Deserialized word: " + word.getWord());
    }
}
