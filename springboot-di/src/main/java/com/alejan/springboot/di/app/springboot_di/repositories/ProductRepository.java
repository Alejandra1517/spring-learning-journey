package com.alejan.springboot.di.app.springboot_di.repositories;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

import com.alejan.springboot.di.app.springboot_di.models.Product;

public class ProductRepository {


    private List<Product> data;


    public ProductRepository(){
        this.data = Arrays.asList(
            new Product(1L, 100L, "Prueba equipo 1");
            new Product(2L, 200L, "Prueba equipo 2");
            new Product(3L, 100L, "Prueba equipo 3");
        )
    }

    public List<Product> findAll(){
        return data;
    }

    public Optional<Product> findById(Long id){
            return data.stream()
                    .filter(p -> p.getId().equals(id))
                    .findFirst();
    }

}


//referencia a métodos 
// lambdas
// Hilos
// Interfaces funcionales
// streams
// imperactivo / declarativo 
// Optional, java 8

//referencia con lambda 
// int num -> String.valueOf(num)