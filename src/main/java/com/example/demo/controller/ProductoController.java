package com.example.demo.controller;
import java.util.*;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Producto;
import com.example.demo.service.ProductoService;

@RestController
@RequestMapping("/productos")
public class ProductoController {
    
    private final  ProductoService servicio;
    
    
    public ProductoController(ProductoService servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public List<Producto> listar(){
        return servicio.listar();
    }

    @GetMapping("/{id}")
    public Producto obtener(@PathVariable int id){
        return servicio.obtenerPorId(id);
    }
}
