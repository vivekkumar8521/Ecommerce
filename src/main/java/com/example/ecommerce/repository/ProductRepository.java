package com.example.ecommerce.repository;

import com.example.ecommerce.Entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product.product, Long> {

    }


