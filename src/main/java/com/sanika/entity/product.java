package com.sanika.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Entity(name="products")
public class product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message="Name is required")
    @Size(min=5,max=10,message="product name should be atleast 5 char amd max 10 char")
    private String name;

    @NotNull(message="Price is required")
    @Positive(message="price should be positve")
    private Double price;

    @NotBlank(message="Category is required")
    private String category;

    @NotNull(message="Quantity is required")
    private Integer quantity;
}