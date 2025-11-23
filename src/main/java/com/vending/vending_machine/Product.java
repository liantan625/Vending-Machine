package com.vending.vending_machine;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity // Tells Spring: "Make a table in the DB for this"
@Data   // Tells Lombok: "Auto-generate Getters/Setters"
@NoArgsConstructor // Generates empty constructor
@AllArgsConstructor // Generates constructor with all arguments
public class Product {

    @Id // This is the Primary Key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-increment ID (1, 2, 3...)
    private Long id;

    private String name;
    private int amountAvailable;
    private double cost;
}