package com.example.service;

import java.security.PublicKey;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.entity.Product;
import com.example.exceptionhandler.InsufficientStockException;
import com.example.repository.ProductRepository;


@Service
public class ProductService {

   
    @Autowired
    public ProductRepository productRepository;

    @Transactional
    public String purchaseProduct(Long productId, int quantity) {
 
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if (product.getStock() < quantity) {
            throw new InsufficientStockException("Not enough stock available for product: " + product.getName());
        }

        product.setStock(product.getStock() - quantity);
        productRepository.save(product);

        return "Purchase successful! Remaining stock: " + product.getStock();
    }
}
