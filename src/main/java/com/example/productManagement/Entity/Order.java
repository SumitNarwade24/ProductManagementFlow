package com.example.productManagement.Entity;

import com.example.productManagement.Entity.User;
import jakarta.persistence.*;

@Entity
@Table(name = "orders")
public class Order{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User user;

    private Double totalAmount;

    private String status;
}