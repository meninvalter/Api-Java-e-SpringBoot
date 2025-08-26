package com.exemplo.demo.controller;

import com.exemplo.demo.dto.ProductDTO;
import com.exemplo.demo.exception.ResourceNotFoundException;
import com.exemplo.demo.model.Product;
import com.exemplo.demo.repository.ProductRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductRepository repository;

    @GetMapping
    public List<Product> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getById(@PathVariable Long id) {
        Product product = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Produto não encontrado: " + id));
        return ResponseEntity.ok(product);
    }

    @PostMapping
    public Product create(@Valid @RequestBody ProductDTO dto) {
        Product product = new Product(null, dto.getName(), dto.getPrice());
        return repository.save(product);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> update(@PathVariable Long id, @Valid @RequestBody ProductDTO dto) {
        repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Produto não encontrado: " + id));
        Product product = new Product(id, dto.getName(), dto.getPrice());
        return ResponseEntity.ok(repository.save(product));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Produto não encontrado: " + id));
        repository.delete(id);
        return ResponseEntity.noContent().build();
    }
}
