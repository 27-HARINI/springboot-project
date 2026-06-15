package com.example.frontbackend;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
@RestController
public class CalcController {
    @GetMapping("/calc/add/{n1}/{n2}")
    public Map<String,Object>add(@PathVariable int n1, @PathVariable int n2)
    {
        return Map.of("operation","ADDITION","result",n1+n2);
    }
    @GetMapping("/calc/sub/{n1}/{n2}")
    public Map<String,Object>sub(@PathVariable int n1, @PathVariable int n2)
    {
        return Map.of("operation","SUBTRACTION","result",n1-n2);
    }
    @GetMapping("/calc/mul/{n1}/{n2}")
    public Map<String,Object>mul(@PathVariable int n1, @PathVariable int n2)
    {
        return Map.of("operation","MULTIPLICATION","result",n1*n2);
    }
    @GetMapping("/calc/div/{n1}/{n2}")
    public Map<String,Object>div(@PathVariable int n1, @PathVariable int n2)
    {
        return Map.of("operation","DIVISION","result",n1/n2);
    }
    @GetMapping("/calc/sqr/{n1}")
    public Map<String,Object>sqr(@PathVariable double n1)
    {
        return Map.of("operation","SQUARE ROOT","result",Math.sqrt(n1));
    }
    @GetMapping("/calc/pow/{n1}/{n2}")
    public Map<String,Object>pow(@PathVariable double n1, @PathVariable double n2)
    {
        return Map.of("operation","POWER","result",Math.pow(n1,n2));
    }
    @GetMapping("/calc/log/{n1}")
    public Map<String,Object>log(@PathVariable double n1)
    {
        return Map.of("operation","LOG","result",Math.log10(n1));
    }
    @GetMapping("/calc/sin/{n1}")
    public Map<String,Object>sin(@PathVariable double n1)
    {
        return Map.of("operation","SIN","result",Math.sin(Math.toRadians(n1)));
    }
    @GetMapping("/calc/cos/{n1}")
    public Map<String,Object>cos(@PathVariable double n1)
    {
        return Map.of("operation","COS","result",Math.cos(Math.toRadians(n1)));
    }
    @GetMapping("/calc/tan/{n1}")
    public Map<String,Object> tan(@PathVariable double n1)
    {
        return Map.of("operation","TAN","result",Math.tan(Math.toRadians(n1)));
    }
    @GetMapping("/matrix/spiral")
    public List<Integer> spiralOrder()
    {
        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        List<Integer> result = new ArrayList<>();
        int top = 0;
        int bottom = matrix.length - 1;
        int left = 0;
        int right = matrix[0].length - 1;
        while (top <= bottom && left <= right)
        {
            for (int i = left; i <= right; i++)
            {
                result.add(matrix[top][i]);
            }
            top++;
            for (int i = top; i <= bottom; i++)
            {
                result.add(matrix[i][right]);
            }
            right--;
            if (top <= bottom)
            {
                for (int i = right; i >= left; i--)
                {
                    result.add(matrix[bottom][i]);
                }
                bottom--;
            }
            if (left <= right)
            {
                for (int i = bottom; i >= top; i--)
                {
                    result.add(matrix[i][left]);
                }
                left++;
            }
        }
        return result;
    }
}

