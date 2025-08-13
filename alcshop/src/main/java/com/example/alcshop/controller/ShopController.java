package com.example.alcshop.controller;

import com.example.alcshop.model.Shop;
import com.example.alcshop.service.ShopService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/shops")
@RequiredArgsConstructor
@CrossOrigin
public class ShopController {

    private final ShopService shopService;

    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @PostMapping
    public ResponseEntity<Shop> createShop(Authentication auth, @Valid @RequestBody Shop shop) {
        return ResponseEntity.ok(shopService.createShop(auth.getName(), shop));
    }

    @GetMapping
    public ResponseEntity<List<Shop>> listShops() {
        return ResponseEntity.ok(shopService.listAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Shop> getShop(@PathVariable Long id) {
        return ResponseEntity.ok(shopService.getById(id));
    }
}
