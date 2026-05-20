package com.example.deliveryapi.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_orders")
@Data
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private LocalDate createdAt;

    @Column(nullable = false)
    private String status; // Ex: Pendente, Preparando, Entregue

    @Column(nullable = false)
    private Double totalValue;

    // Esse método roda automaticamente logo antes do pedido ser salvo no banco
    // Garantindo que a data e ahora fiquem registradas perfeitamente
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDate.now();
        this.status = "PENDENTE"; // Todo pedido nasce como PENDENTE
    }

}
