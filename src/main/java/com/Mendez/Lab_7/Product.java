package com.Mendez.Lab_7;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data // Generates Getters, Setters, toString(), equals(), and hashCode()
@NoArgsConstructor // Generates a constructor with no arguments
@AllArgsConstructor // Generates a constructor with all fields
public class Product {

    private Long id;       // Unique identifier [cite: 16]
    private String name;   // Name of the product [cite: 16]
    private Double price;  // Price of the product [cite: 16]
}