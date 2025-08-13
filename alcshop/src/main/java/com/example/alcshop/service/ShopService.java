package com.example.alcshop.service;

import com.example.alcshop.model.Shop;
import com.example.alcshop.model.User;
import com.example.alcshop.repository.ShopRepository;
import com.example.alcshop.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ShopService {
    private final ShopRepository shopRepository;
    private final UserRepository userRepository;

    public Shop createShop(String ownerEmail, Shop shop) {
        User owner = userRepository.findByEmail(ownerEmail).orElseThrow();
        shop.setOwner(owner);
        return shopRepository.save(shop);
    }

    public List<Shop> listAll() {
        return shopRepository.findAll();
    }

    public Shop getById(Long id) {
        return shopRepository.findById(id).orElseThrow();
    }
}
