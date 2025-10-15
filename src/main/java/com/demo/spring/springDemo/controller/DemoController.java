package com.demo.spring.springDemo.controller;

import com.demo.spring.springDemo.model.Product;
import com.demo.spring.springDemo.view.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.sql.*;
import java.util.List;

@RestController
public class DemoController {
    @Autowired
    ProductService productService;

    @GetMapping("/products")
    public List<Product> getProducts(){
        return productService.getProducts();
    }
    @GetMapping("/product/{id}")
    public Product getProduct(@PathVariable int id){
        return productService.getProduct(id);
    }
    @PostMapping("/addProduct")
    public boolean addProduct(@RequestBody Product product){
        return productService.addProduct(product);
    }
    @PutMapping("/updateProduct/{id}")
    public Product updateProduct(@PathVariable int id, @RequestBody Product product){
        return  productService.updateProduct(id, product);
    }
    // Delete product
    @DeleteMapping("/deleteProduct/{id}")
    public String deleteProduct(@PathVariable int id) {
        return productService.deleteProduct(id);
    }

    // Find by name
    @GetMapping("/name/{name}")
    public List<Product> getProductsByName(@PathVariable String name) {
        return productService.getProductsByName(name);
    }

    //  Find by price
    @GetMapping("/price/{price}")
    public List<Product> getProductsByPrice(@PathVariable Double price) {
        return productService.getProductsByPrice(price);
    }

    // Find product(s) by both name and price
    @GetMapping("/findByNameAndPrice")
    public List<Product> getProductsByNameAndPrice(
            @RequestParam("name") String name,
            @RequestParam("price") Double price) {
        return productService.getProductsByNameAndPrice(name, price);
    }


    // Find where price > given value
    @GetMapping("/price/greaterthan/{price}")
    public List<Product> getProductsByPriceGreaterThan(@PathVariable Double price) {
        return productService.getProductsByPriceGreaterThan(price);
    }

}