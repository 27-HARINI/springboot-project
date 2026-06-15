package com.example.sample;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Learn {
    @GetMapping("/hi/{name}")
    public String display(@PathVariable String name){
        return "hi "+name;
    }
}
