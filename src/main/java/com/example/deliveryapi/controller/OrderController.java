package com.example.deliveryapi.controller;

import com.example.deliveryapi.model.Order;
import com.example.deliveryapi.model.OrderItem;
import com.example.deliveryapi.model.Product;
import com.example.deliveryapi.repository.OrderItemRepository;
import com.example.deliveryapi.repository.ProductRepository;
import com.example.deliveryapi.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Autowired
    private ProductRepository productRepository;

    // 1. FECHAR UM NOVO PEDIDO (CARRINHO DE COMPRAS)
    @PostMapping
    public ResponseEntity<?> createOrder(@RequestBody List<OrderItem> itemsInput) {
        if (itemsInput == null || itemsInput.isEmpty()) {
            return ResponseEntity.badRequest().body("Erro: O pedido deve conter pelo menos um item.");
        }

        // Criamos o pedido principal primeiro
        Order order = new Order();
        order.setTotalValue(0.0);

        // Salvamos o pedido para o banco gerar o ID dele
        order = orderRepository.save(order);

        Double totalAcumulado = 0.0;
        List<OrderItem> itensParaSalvar = new ArrayList<>();

        // Atenção total a esta linha do laço FOR:
        for (OrderItem input : itemsInput) {

            // Buscamos o produto no banco pelo ID enviado
            Product product = productRepository.findById(input.getProduct().getId()).orElse(null);

            if (product == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Erro: Produto com ID " + input.getProduct().getId() + " não existe no cardápio.");
            }

            // Montamos o item do pedido com os dados oficiais do banco
            OrderItem item = new OrderItem();
            item.setOrder(order);
            item.setProduct(product);
            item.setQuantity(input.getQuantity());
            item.setPrice(product.getPrice());

            // Calculamos o subtotal desse item e somamos no total
            totalAcumulado += product.getPrice() * input.getQuantity();

            itensParaSalvar.add(item);
        } // <-- O laço do FOR fecha exatamente aqui!

        // Salvamos todos os itens do carrinho no banco
        orderItemRepository.saveAll(itensParaSalvar);

        // Atualizamos o pedido principal com o valor final somado
        order.setTotalValue(totalAcumulado);
        orderRepository.save(order);

        return ResponseEntity.status(HttpStatus.CREATED).body(order);
    }
}
