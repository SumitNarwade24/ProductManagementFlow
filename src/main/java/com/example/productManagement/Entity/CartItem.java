package com.example.productManagement.Entity;

import com.example.productManagement.Entity.Cart;
import com.example.productManagement.Entity.Product;
import jakarta.persistence.*;

@Entity
public class CartItem{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Cart cart;

    @ManyToOne
    private Product product;

    private Integer quantity;
}