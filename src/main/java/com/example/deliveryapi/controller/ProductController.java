package com.example.deliveryapi.controller;

import com.example.deliveryapi.model.Product;
import com.example.deliveryapi.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products") // Todas as rotas deste controller começam com /products
public class ProductController {

    @Autowired
    private ProductRepository productRepository;

    // 1 - Cadastrar um novo produto no cardápio
    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        Product newProduct = productRepository.save(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(newProduct);
    }

    // 2 - Listar todos os produtos no cardápio
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        List<Product> products = productRepository.findAll();
        return ResponseEntity.ok(products);
    }

    // 3 - Buscar um produto pelo ID
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Integer id) {
        return productRepository.findById(id)
                .map(product -> ResponseEntity.ok(product))
                .orElse(ResponseEntity.notFound().build());
    }

    // 4 - Deletar um produto do cardápio
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProductById(@PathVariable Integer id) {
        if (!productRepository.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Erro: Produto não encontrado.");
        }
        productRepository.deleteById(id);
        return ResponseEntity.ok("Produto removido do cardápio com sucesso!");
    }
}
