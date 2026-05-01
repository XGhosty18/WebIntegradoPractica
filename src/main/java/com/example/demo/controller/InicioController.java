package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class InicioController {
    @GetMapping("/")
    public String inicio(){
        return "Como están muchachos";
    }
    @GetMapping("/ventas")
    public String ventas(){
        return "Opcion de Ventas";
    }
    
}