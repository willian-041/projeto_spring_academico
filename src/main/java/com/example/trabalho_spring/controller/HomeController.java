package com.example.trabalho_spring.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "🚀 API Spring Boot rodando com sucesso!";
    }

    @GetMapping("/teste")
    public String teste() {
        return "✅ Endpoint de teste funcionando!";
    }
}
