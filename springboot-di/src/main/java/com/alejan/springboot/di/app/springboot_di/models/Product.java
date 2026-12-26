package com.alejan.springboot.di.app.springboot_di.models;

public class Product {

    public Long id;
    public Long price; 
    public String name; 

    public Product(){

    }

    public Product(Long id, Long price, String name){
        this.id = id;
        this.price = price;
        this.name = name;
    }

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return id; 
    }

    public void setPrice(Long price){
        this.price = price;
    }

    public Long getPrice(){
        return price;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }

}
