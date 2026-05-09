package com.Teach.ProjectSpring.dto.response;

import com.Teach.ProjectSpring.model.Product;

import java.math.BigDecimal;

public record ProductResponseDTO(Long id, String name, BigDecimal price) {
    public static ProductResponseDTO modelToDto(Product product){
        return new ProductResponseDTO(product.getId(),product.getName(), product.getPrice());
    }
}
