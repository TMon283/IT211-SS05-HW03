package com.example.it211ss05hw03.service;

import com.example.it211ss05hw03.model.entity.Product;

import java.util.List;

public interface ProductService {
    List<Product> getProducts();
    Product getProductById(Long id);
    Product addProduct(Product product);
}
