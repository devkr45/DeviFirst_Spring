package com.example.demo.Controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class HelloController {
    
    @GetMapping("/News")
    public String getNews(){

        return "Here is the news! and everything it should cover o create a Hello World controller in Spring Boot, you need to use theereof.";
    }
}
