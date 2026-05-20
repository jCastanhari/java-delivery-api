package com.example.deliveryapi.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "tb_order_items")
@Data
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // - Muitos itens de pedido podem pertencer a um unico pedido
    @ManyToOne
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    // - Muitos itens de pedido podem fazer referencia ao mesmo produto do cardápio
    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Column(nullable = false)
    private Integer quantity;

    @Column(nullable = false)
    private Double price; // - Preço unitario cobrado no momento da compra
}
