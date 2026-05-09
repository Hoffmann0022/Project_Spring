package com.Teach.ProjectSpring.controller;

import com.Teach.ProjectSpring.dto.request.ProductPatchDTO;
import com.Teach.ProjectSpring.dto.request.ProductRequestDTO;
import com.Teach.ProjectSpring.dto.response.ProductResponseDTO;
import com.Teach.ProjectSpring.model.Product;
import com.Teach.ProjectSpring.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService service){
        this.service = service;
    }

    @GetMapping
    public List<ProductResponseDTO> read(){
        return service.read();
    }

    @GetMapping("/filter")
    public List<ProductResponseDTO> filterByDate(
            @RequestParam LocalDateTime startDate,
            @RequestParam LocalDateTime endDate
    ) {

        return service.filterByDate(startDate, endDate);
    }

    @GetMapping("/{id}")
    public ProductResponseDTO searchId(@PathVariable Long id){
        return service.searchId(id);
    }

    @PostMapping
    public ProductResponseDTO create(@RequestBody ProductRequestDTO productRequestDTO){
        return service.create(productRequestDTO);
    }

    @PatchMapping("/{id}")
    public Product update(@PathVariable Long id, @RequestBody ProductPatchDTO productPatchDTO){
        return service.update(id, productPatchDTO);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        service.delete(id);
    }

}
