package com.example.watch_shop.service;

import com.example.watch_shop.model.Product;

import java.util.List;

public interface ProductService {
    Product addProduct(Product product);
    List<Product> getAllProducts();
    Product getProductById(String id);
    Product updateProduct(String id, Product product);
    void deleteProduct(String id);
}
