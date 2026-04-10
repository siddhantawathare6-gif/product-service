package com.commerce.product.service;

import com.commerce.product.entity.Product;

import java.util.List;

public interface ProductService {

    Product save(Product product);

    List<Product> getAll();

    Product getById(Long id);

    Product reduceStock(Long productId, int qty);
}
