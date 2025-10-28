package com.poncegl.HelloSpring.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String init(){
        return "Hello from Spring Boot";
    }
}
