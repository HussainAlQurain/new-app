package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class FlashCard {


    @GetMapping("/flashCard")
    public String flashCard(){
        return "flashCard";
    }
}
