package com.SpringBoot.Basics;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Car {
    private double price;

//    private Dog dog = new Dog(); if I never use @Autowired annotation

    @Autowired
    private Dog dog; //dependency injection

    @GetMapping("/ok")
    public String ok(){
        return dog.run();
    }
}
