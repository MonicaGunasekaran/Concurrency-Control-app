package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.dto.PurchaseRequestDto;
import com.example.service.ProductService;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/products")
public class ProductController {

   @Autowired
   public ProductService productService;

    @PostMapping("/{productId}/purchase")
    public ResponseEntity<Map<String, String>> purchaseProduct(
            @PathVariable Long productId,
            @RequestBody PurchaseRequestDto request) {

        String resultMessage = productService.purchaseProduct(productId, request.quantity());

        Map<String, String> response = new HashMap<>();
        response.put("status", "Success");
        response.put("message", resultMessage);

        return ResponseEntity.ok(response); 
    }
}
