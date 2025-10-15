package com.demo.spring.springDemo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class UiController {
    @GetMapping("/hello")
    public String viewProducts(Model model){
        model.addAttribute("hello","Hello CSE");
        return "Hello";
    }
    @GetMapping("/displayProducts")
    public String displayproducts(Model model)
    {
        model.addAttribute("products","Hello CSE");
        return "productList";
    }
}