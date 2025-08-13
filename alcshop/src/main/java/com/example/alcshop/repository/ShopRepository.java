package com.example.alcshop.repository;

import com.example.alcshop.model.Shop;
import com.example.alcshop.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ShopRepository extends JpaRepository<Shop, Long> {
    List<Shop> findByOwner(User owner);
}
