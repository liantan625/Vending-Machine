package com.vending.vending_machine;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController // Tells Spring: "This class handles Web/API requests"
@RequestMapping("/api/products") // The base URL. All endpoints here start with this.
public class ProductController {

    @Autowired // Dependency Injection: Spring automatically gives us the Repository we created earlier.
    private ProductRepository productRepo;

    // Endpoint 1: Get all products
    // URL: GET http://localhost:8080/api/products
    @GetMapping
    public List<Product> getAllProducts() {
        return productRepo.findAll(); // The "Magic Manager" doing the work!
    }

    // Endpoint 2: Add a new product
    // URL: POST http://localhost:8080/api/products
    @PostMapping
    public Product addProduct(@RequestBody Product newProduct) {
        return productRepo.save(newProduct); // Saves to DB and returns the saved item
    }

    @Autowired
    private VendingService vendingService;

    // Endpoint 3: Buy an item
    // URL: POST http://localhost:8080/api/products/buy?userId=1&productId=1
    @PostMapping("/buy")
    public Product buyItem(@RequestParam Long userId, @RequestParam Long productId) {
        return vendingService.buyProduct(userId, productId);
    }
}