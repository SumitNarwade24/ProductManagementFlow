package com.example.productManagement.Entity;

import com.example.productManagement.Entity.User;
import jakarta.persistence.*;

@Entity
public class Cart{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    private User user;
}