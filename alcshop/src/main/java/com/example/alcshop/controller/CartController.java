package com.example.alcshop.controller;

import com.example.alcshop.model.Product;
import com.example.alcshop.repository.ProductRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
@CrossOrigin
public class CartController {

    private final ProductRepository productRepository;
    private static final BigDecimal GST_RATE = new BigDecimal("0.18");

    @PostMapping("/price")
    public ResponseEntity<CartPriceResponse> calculatePrice(@Valid @RequestBody CartPriceRequest req) {
        BigDecimal subtotal = BigDecimal.ZERO;

        for (CartItem item : req.getItems()) {
            Product p = productRepository.findById(item.getProductId()).orElseThrow();
            if (p.getTotalStock() < item.getQty()) {
                throw new IllegalArgumentException("Insufficient stock for product ID: " + p.getId());
            }
            subtotal = subtotal.add(p.getSellingPrice().multiply(BigDecimal.valueOf(item.getQty())));
        }

        BigDecimal gst = subtotal.multiply(GST_RATE).setScale(2, RoundingMode.HALF_UP);
        BigDecimal total = subtotal.add(gst).setScale(2, RoundingMode.HALF_UP);

        return ResponseEntity.ok(new CartPriceResponse(
                subtotal.setScale(2, RoundingMode.HALF_UP),
                gst,
                total
        ));
    }

    @Data
    public static class CartItem {
        @NotNull
        private Long productId;
        @Min(1)
        private int qty;
    }

    @Data
    public static class CartPriceRequest {
        @NotNull
        private List<CartItem> items;
    }

    @Data
    public static class CartPriceResponse {
        private final BigDecimal subtotal;
        private final BigDecimal gst;
        private final BigDecimal total;
    }
}
