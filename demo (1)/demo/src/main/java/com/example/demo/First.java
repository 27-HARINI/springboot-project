package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class First {
    @GetMapping("/name")
    public String sayHello(){return "HARINI";}
    @GetMapping("/age")
    public String age(){return "20";}
    @GetMapping("/color")
    public String color(){return "my favourite color is pink";}
}
