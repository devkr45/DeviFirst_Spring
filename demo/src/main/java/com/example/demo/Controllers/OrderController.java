package com.example.demo.Controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {

    @GetMapping("/order")

    public String order (@RequestParam(name = "menuList") String item){

        return "Your order for" + item + "has been recieved.";
    }
}
