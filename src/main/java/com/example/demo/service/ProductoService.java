package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import com.example.demo.model.Producto;

@Service
public class ProductoService {
    private List<Producto> lista = new ArrayList<>();

    public ProductoService(){
        lista.add(new Producto(1, "Laptop", 2500));
        lista.add(new Producto(2, "Mouse", 50));
        lista.add(new Producto(3, "Monitor", 600));
        lista.add(new Producto(4, "Teclado", 245));
        lista.add(new Producto(5, "Audifonos", 180));
    }
    public List<Producto> listar(){
        return lista;
    }
    
    
    public Producto obtenerPorId(int id){
        return lista.stream()
        .filter(p -> p.getId() == id)
        .findFirst()
        .orElse(null);
    }
}
