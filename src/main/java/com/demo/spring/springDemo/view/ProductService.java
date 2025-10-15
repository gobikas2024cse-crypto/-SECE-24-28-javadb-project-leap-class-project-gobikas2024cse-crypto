
package com.demo.spring.springDemo.view;

import com.demo.spring.springDemo.model.Product;
import com.demo.spring.springDemo.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    static List<Product> products = new ArrayList<>();
    @Autowired
    ProductRepo productRepo;

    public boolean addProduct(Product product){
        return productRepo.save(product) != null;
    }
    public List<Product> getProducts(){
        return productRepo.findAll();
    }
    public Product getProduct(int id){
        Optional<Product> product=productRepo.findById(id);
        if(product.isPresent()){
            return product.get();
        }
        //return products.get(id);
        return null;
    }
    public Product updateProduct(int id, Product updatedProduct) {
        Optional<Product> existingProductOpt = productRepo.findById(id);
        if (existingProductOpt.isPresent()) {
            Product existingProduct = existingProductOpt.get();
            existingProduct.setName(updatedProduct.getName());
            existingProduct.setPrice(updatedProduct.getPrice());
            return productRepo.save(existingProduct); // save updates to DB
        } else {
            return null; // or throw exception if you prefer
        }
    }
    public String deleteProduct(int id){
        productRepo.deleteById(id);
        return "Product Deleted";

    }
    //  Find product(s) by name
    public List<Product> getProductsByName(String name) {
        return productRepo.findByName(name);
    }

    //  Find product(s) by price
    public List<Product> getProductsByPrice(Double price) {
        return productRepo.findByPrice(price);
    }

    //  Find products by both name and price
    public List<Product> getProductsByNameAndPrice(String name, Double price) {
        return productRepo.findByNameAndPrice(name, price);
    }

    //  Find products with price greater than given value
    public List<Product> getProductsByPriceGreaterThan(Double price) {
        return productRepo.findByPriceGreaterThan(price);
    }

}