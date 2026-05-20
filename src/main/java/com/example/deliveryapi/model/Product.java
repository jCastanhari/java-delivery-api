package com.example.deliveryapi.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "tb_products")
@Data
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String name;

    @Column(length = 500)
    private String description;

    @Column(nullable = false)
    private Double price;

    @Column(nullable = false)
    private Integer stockQuantity; // - Quantidade em estoque
}
