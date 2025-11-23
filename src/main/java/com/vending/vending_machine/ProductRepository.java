package com.vending.vending_machine;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    // We don't need to write ANY code here!
    // extending JpaRepository gives us .save(), .findById(), .findAll() for free.
}