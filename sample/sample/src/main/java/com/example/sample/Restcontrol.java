package com.example.sample;

import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RestController;

@RestController
public class Restcontrol
{
        @GetMapping("/myhtml2")
        public String sayhello()
        {
            return "<h1 style= 'color:purple;'>Hello</h1>"+"<p> Im harini of 3rd Year IT Department <br> Im happily learning Java FSD<br> If u wish join the class<br> Contact number:8610102479 <br> <img src=https://images.pexels.com/photos/37308562/pexels-photo-37308562.jpeg width=400 height=400><br><br><br><img src='/pexels-photo-27674976.jpeg' width=400 height=400></p>";
        }
}

