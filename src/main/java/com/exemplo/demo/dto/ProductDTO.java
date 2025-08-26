package com.exemplo.demo.dto;

import jakarta.validation.constraints.*;
public class ProductDTO {
    @NotBlank(message = "Nome do produto é obrigatório")
    private String name;
    @NotNull(message = "Preço é obrigatório")
    @Min(value = 0, message = "Preço deve ser >= 0")
    private Double price;
// getters e setters vv11

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }
}