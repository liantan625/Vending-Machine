package com.vending.vending_machine;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController // Tells Spring: "This class handles Web/API requests"
@RequestMapping("/api/user") // The base URL. All endpoints here start with this.
public class UserController {

    @Autowired // Dependency Injection: Spring automatically gives us the Repository we created earlier.
    private UserRepository userRepo;

    // Endpoint 1: Get all products
    // URL: GET http://localhost:8080/api/user
    @GetMapping
    public List<User> getAllUsers() {
        return userRepo.findAll(); // The "Magic Manager" doing the work!
    }

    // Endpoint 2: Add a new product
    // URL: POST http://localhost:8080/api/user
    @PostMapping
    public User addUser(@RequestBody User newUser) {
        return userRepo.save(newUser); // Saves to DB and returns the saved item
    }

}