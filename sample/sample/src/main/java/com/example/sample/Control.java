package com.example.sample;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class Control {
    @GetMapping("/myhtml")
    @ResponseBody
    public String sayhello(){
        return "<h1> hii <//h1>" + "<h2> how r u </h2>" +"<p> Im harini of 3rd Year IT Department <br> Im happily learning Java FSD<br> If u wish join the class<br> Contact number:8610102479 ";
    }
}
