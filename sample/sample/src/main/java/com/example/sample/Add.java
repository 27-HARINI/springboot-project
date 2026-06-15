package com.example.sample;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Add {
    @GetMapping ("/Add/add/{num1}/{num2}")
    public String sum(@PathVariable int num1,@PathVariable int num2)
    {
        return "Addition:"+ (num1+num2);
    }
    @GetMapping ("/Add/sub/{num1}/{num2}")
    public String sub(@PathVariable int num1,@PathVariable int num2)
    {
        return "Subtraction: "+ (num1-num2);
    }
    @GetMapping ("/Add/mul/{num1}/{num2}")
    public String mul(@PathVariable int num1,@PathVariable int num2)
    {
        return "Multiplication: "+ (num1*num2);
    }
    @GetMapping ("/Add/div/{num1}/{num2}")
    public String div(@PathVariable int num1,@PathVariable int num2)
    {
        return "Subtraction: "+ (num1/num2);
    }
    @GetMapping ("/name/{name}")
    public String check(@PathVariable String name)
    {
        if(name.equals("harini"))
        {
            return "Its my name";
        }
        else {
            return"Its not my name";
        }
    }
    @GetMapping ("/climate/{climate}")
    public String check(@PathVariable int climate) {
        if (climate < 0) {
            return "It is Shivering";
        } else if (climate >= 0 && climate < 15) {
            return "It is chill";
        } else if (climate >= 15 && climate < 24) {
            return "happy";
        } else if (climate >= 24 && climate < 30) {
            return "towards hot";
        } else if (climate >= 30 && climate <= 32) {
            return "Hotter";
        } else {
            return "OMG";
        }
    }
    @GetMapping ("/intro/{name}/{city}/{course}")
    public String intro(@PathVariable String name,@PathVariable String city,@PathVariable String course)
        {
            return "Hello ,I am" + name + " , from " + city + ", welcome to " + course;
        }
}
