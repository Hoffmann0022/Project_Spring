package com.Teach.ProjectSpring.service;

import com.Teach.ProjectSpring.dto.ProductResponseDTO;
import com.Teach.ProjectSpring.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class ProductService {
    private List<Product> productList = new ArrayList<>();
    private AtomicLong counterId = new AtomicLong(1);

    public List<ProductResponseDTO> read(){
        return productList.stream()
                .map(product -> new ProductResponseDTO(
                        product.getId(),
                        product.getName(),
                        product.getPrice()))
                .collect(Collectors.toList());
    }

    public ProductResponseDTO searchId(Long id){
        Product product = search(id);

        return new ProductResponseDTO(product.getId(), product.getName(), product.getPrice());
    }

    public ProductResponseDTO create(ProductResponseDTO productResponseDTO){
        Product product = new Product(
                counterId.getAndDecrement(),
                productResponseDTO.getName(),
                productResponseDTO.getPrice()
        );

        productList.add(product);

        return new ProductResponseDTO(
                product.getId(),
                product.getName(),
                product.getPrice()
        );
    }

    public ProductResponseDTO update(Long id, ProductResponseDTO productResponseDTO){
        Product product = search(id);

        if (productResponseDTO.getName() != null){
            product.setName(productResponseDTO.getName());
        }

        if (productResponseDTO.getPrice() != null){
            product.setPrice(productResponseDTO.getPrice());
        }

        return new ProductResponseDTO(
                product.getId(),
                product.getName(),
                product.getPrice()
        );
    }

    public void delete(Long id){
        Product product = search(id);
        productList.remove(product);
    }

    private Product search(Long id){
        return productList.stream()
                .filter(product -> product.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Produto não encontrado!"));
    }
}
