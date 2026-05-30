package com.example.productManagement.DTOs;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductRequestDTO {

    @NotBlank
    private String name;

    private String description;

    @Positive
    private Double price;

    @PositiveOrZero
    private Integer quantity;

    private Long categoryId;
}