package com.example.alcshop.repository;

import com.example.alcshop.model.Product;
import com.example.alcshop.model.Shop;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByShop(Shop shop);
    List<Product> findByAlcoholNameContainingIgnoreCase(String q);
}
