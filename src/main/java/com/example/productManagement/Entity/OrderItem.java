package com.example.productManagement.Entity;

import com.example.productManagement.Entity.Order;
import com.example.productManagement.Entity.Product;
import jakarta.persistence.*;

@Entity
public class OrderItem{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Order order;

    @ManyToOne
    private Product product;

    private Integer quantity;

    private Double price;
}