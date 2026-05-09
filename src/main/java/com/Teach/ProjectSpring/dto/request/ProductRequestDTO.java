package com.Teach.ProjectSpring.dto.request;

import com.Teach.ProjectSpring.model.Product;

import java.math.BigDecimal;

public record ProductRequestDTO( String name, BigDecimal price ) {
    public Product dtoToModel(){
        return new Product(this.name(), this.price());
    }
}
