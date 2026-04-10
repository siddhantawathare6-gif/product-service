package com.commerce.product.service.impl;

import com.commerce.product.entity.Product;
import com.commerce.product.exception.InsufficientStockException;
import com.commerce.product.exception.ProductNotFoundException;
import com.commerce.product.repository.ProductRepository;
import com.commerce.product.service.ProductService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Data
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;

    public Product save(Product product) {
        product.setInStock(product.getQuantity() > 0);
        return repository.save(product);
    }

    public List<Product> getAll() {
        return repository.findAll();
    }

    public Product getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product not found"));
    }

    public Product reduceStock(Long productId, int qty) {
        Product product = getById(productId);

        if (product.getQuantity() < qty) {
            throw new InsufficientStockException("Insufficient stock");
        }

        product.setQuantity(product.getQuantity() - qty);
        product.setInStock(product.getQuantity() > 0);

        return repository.save(product);
    }
}
