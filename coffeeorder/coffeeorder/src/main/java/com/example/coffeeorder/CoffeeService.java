package com.example.coffeeorder;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class CoffeeService {
    private final List<String> orders= new ArrayList<>();
    public String setCoffee(CoffeeModel coffee)
    {
        orders.add(String.valueOf(coffee));
        return "Order placed for: "+coffee;
    }
    public List<String>getCoffee()
    {
        return orders;
    }

    public CoffeeModel orderCoffee(CoffeeModel coffee) {
        return coffee;
    }
}
