package com.example.productManagement.Service;

import com.example.productManagement.DTOs.ProductRequestDTO;
import com.example.productManagement.Entity.Product;

import java.util.List;

public interface ProductService {

    Product createProduct(ProductRequestDTO dto);

    List<Product> getAllProducts();

    Product updateProduct(Long id,
                          ProductRequestDTO dto);

    void deleteProduct(Long id);
}