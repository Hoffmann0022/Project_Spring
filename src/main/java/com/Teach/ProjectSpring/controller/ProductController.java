package com.Teach.ProjectSpring.controller;

import com.Teach.ProjectSpring.dto.ProductResponseDTO;
import com.Teach.ProjectSpring.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService service){
        this.service = service;
    }

    @GetMapping
    public List<ProductResponseDTO> read(){
        return service.read();
    }

    @GetMapping("/{id}")
    public ProductResponseDTO searchId(@PathVariable Long id){
        return service.searchId(id);
    }

    @PostMapping
    public ProductResponseDTO create(@RequestBody ProductResponseDTO productResponseDTO){
        return service.create(productResponseDTO);
    }

    @PatchMapping("/{id}")
    public ProductResponseDTO update(@PathVariable Long id, @RequestBody ProductResponseDTO productResponseDTO){
        return service.update(id, productResponseDTO);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        service.delete(id);
    }

}
