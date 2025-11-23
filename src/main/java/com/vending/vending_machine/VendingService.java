package com.vending.vending_machine;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.vending.vending_machine.exception.ResourceNotFoundException;
import com.vending.vending_machine.exception.InsufficientFundsException;

@Service // Tells Spring: "This holds business logic"
public class VendingService {

    @Autowired
    private ProductRepository productRepo;

    @Autowired
    private UserRepository userRepo;

    // The logic to buy something
    @Transactional
    public Product buyProduct(Long userId, Long productId) {
        
        // 1. Find User (Throw 404 if missing)
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + userId));

        // 2. Find Product (Throw 404 if missing)
        Product product = productRepo.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with ID: " + productId));

        // 3. Check Stock (Throw 400 Bad Request - we can reuse RuntimeException or make a new one)
        if (product.getAmountAvailable() < 1) {
            throw new RuntimeException("Product is out of stock!"); 
        }

        // 4. Check Balance (Throw 402 Payment Required)
        if (user.getBalance() < product.getCost()) {
            throw new InsufficientFundsException("Insufficient funds! Cost: " + product.getCost() + ", You have: " + user.getBalance());
        }

        // 5. Transaction
        user.setBalance(user.getBalance() - product.getCost());
        product.setAmountAvailable(product.getAmountAvailable() - 1);

        userRepo.save(user);
        productRepo.save(product);

        return product;
    }
}