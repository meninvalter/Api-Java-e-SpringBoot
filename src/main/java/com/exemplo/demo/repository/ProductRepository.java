package com.exemplo.demo.repository;

import com.exemplo.demo.model.Product;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import org.springframework.stereotype.Repository;

import java.io.File;
import java.io.IOException;
import java.util.*;

@Repository
public class ProductRepository {

    private final File file = new File("src/main/resources/products.xml");
    private final XmlMapper xmlMapper = new XmlMapper();

    public List<Product> findAll() {
        try {
            if (!file.exists()) return new ArrayList<>();
            return xmlMapper.readValue(file, new TypeReference<List<Product>>() {});
        } catch (IOException e) {
            throw new RuntimeException("Erro ao ler XML", e);
        }
    }

    public Optional<Product> findById(Long id) {
        return findAll().stream().filter(p -> p.getId().equals(id)).findFirst();
    }

    public Product save(Product product) {
        List<Product> products = findAll();
        if (product.getId() == null) {
            product.setId(products.stream()
                    .mapToLong(p -> p.getId() != null ? p.getId() : 0L)
                    .max().orElse(0L) + 1);
        } else {
            products.removeIf(p -> p.getId().equals(product.getId()));
        }
        products.add(product);
        writeXml(products);
        return product;
    }

    public void delete(Long id) {
        List<Product> products = findAll();
        products.removeIf(p -> p.getId().equals(id));
        writeXml(products);
    }

    private void writeXml(List<Product> products) {
        try {
            xmlMapper.writeValue(file, products);
        } catch (IOException e) {
            throw new RuntimeException("Erro ao escrever XML", e);
        }
    }
}