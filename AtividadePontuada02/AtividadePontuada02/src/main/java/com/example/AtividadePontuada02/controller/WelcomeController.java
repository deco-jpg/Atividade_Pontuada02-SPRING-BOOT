package com.example.AtividadePontuada02.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class WelcomeController {

    @GetMapping("/")
    public Map<String, String> home() {
        return Map.of("mensagem", "Bem-vindo, irmão! :)!");
    }
}