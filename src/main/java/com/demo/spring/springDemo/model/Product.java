//
//package com.demo.spring.springDemo.model;
//
//import jakarta.persistence.Entity;
//import jakarta.persistence.Id;
//import lombok.AllArgsConstructor;
//
//import org.springframework.stereotype.Component;
//
//@Entity
//
//public class Product {
//    @Id
//    private Integer id;
//    private String name;
//    private Double price;
//}
//

package com.demo.spring.springDemo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;
@Entity
@Data

public class Product {

    @Id
    private Integer id;
    private String name;
    private Double price;

    // Default constructor
    public Product() {
    }

    // Parameterized constructor
    public Product(Integer id, String name, Double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    // Getter and Setter for id
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    // Getter and Setter for name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Getter and Setter for price
    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }
}

