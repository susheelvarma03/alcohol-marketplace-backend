package com.example.alcshop.controller;

import com.example.alcshop.model.Product;
import com.example.alcshop.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@CrossOrigin
public class ProductController {

    private final ProductService productService;

    @GetMapping("/products")
    public ResponseEntity<List<Product>> listAllProducts() {
        return ResponseEntity.ok(productService.listAll());
    }

    @GetMapping("/shops/{shopId}/products")
    public ResponseEntity<List<Product>> listProductsByShop(@PathVariable Long shopId) {
        return ResponseEntity.ok(productService.listByShop(shopId));
    }

    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @PostMapping("/shops/{shopId}/products")
    public ResponseEntity<Product> addProduct(Authentication auth,
                                              @PathVariable Long shopId,
                                              @Valid @RequestBody Product product) {
        return ResponseEntity.ok(productService.addToShop(auth.getName(), shopId, product));
    }

    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @PutMapping("/products/{productId}")
    public ResponseEntity<Product> updateProduct(Authentication auth,
                                                 @PathVariable Long productId,
                                                 @RequestBody Product patch) {
        return ResponseEntity.ok(productService.updateProduct(auth.getName(), productId, patch));
    }
}
