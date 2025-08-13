package com.example.alcshop.service;

import com.example.alcshop.model.Product;
import com.example.alcshop.model.Shop;
import com.example.alcshop.model.User;
import com.example.alcshop.repository.ProductRepository;
import com.example.alcshop.repository.ShopRepository;
import com.example.alcshop.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ShopRepository shopRepository;
    private final UserRepository userRepository;

    public Product addToShop(String ownerEmail, Long shopId, Product product) {
        Shop shop = shopRepository.findById(shopId).orElseThrow();
        User owner = userRepository.findByEmail(ownerEmail).orElseThrow();
        if (!shop.getOwner().getId().equals(owner.getId())) {
            throw new IllegalArgumentException("Not owner of this shop");
        }
        product.setShop(shop);
        return productRepository.save(product);
    }

    public List<Product> listAll() {
        return productRepository.findAll();
    }

    public List<Product> listByShop(Long shopId) {
        Shop shop = shopRepository.findById(shopId).orElseThrow();
        return productRepository.findByShop(shop);
    }

    public Product updateProduct(String ownerEmail, Long productId, Product patch) {
        Product p = productRepository.findById(productId).orElseThrow();
        if (!p.getShop().getOwner().getEmail().equals(ownerEmail)) {
            throw new IllegalArgumentException("Not owner of this product's shop");
        }
        if (patch.getSellingPrice() != null) p.setSellingPrice(patch.getSellingPrice());
        if (patch.getTotalStock() != null) p.setTotalStock(patch.getTotalStock());
        if (patch.getAlcoholName() != null) p.setAlcoholName(patch.getAlcoholName());
        if (patch.getDescription() != null) p.setDescription(patch.getDescription());
        return productRepository.save(p);
    }
}
