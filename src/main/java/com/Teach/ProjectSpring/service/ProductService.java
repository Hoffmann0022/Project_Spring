package com.Teach.ProjectSpring.service;

import com.Teach.ProjectSpring.dto.request.ProductPatchDTO;
import com.Teach.ProjectSpring.dto.request.ProductRequestDTO;
import com.Teach.ProjectSpring.dto.response.ProductResponseDTO;
import com.Teach.ProjectSpring.exception.NotFoundException;
import com.Teach.ProjectSpring.model.Product;
import com.Teach.ProjectSpring.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<ProductResponseDTO> read(){
        List<Product> list = this.productRepository.findAll();

        list.forEach(System.out::println);

        return list.stream().map(ProductResponseDTO::modelToDto).toList();
    }

    public List<ProductResponseDTO> filterByDate(
            LocalDateTime startDate,
            LocalDateTime endDate
    ){
        List<Product> list = this.productRepository.findByCreateDateBetween(startDate, endDate);

        list.forEach(System.out::println);

        return list.stream().map(ProductResponseDTO::modelToDto).toList();
    }

    public ProductResponseDTO searchId(Long id){
        Product product = search(id);

        return ProductResponseDTO.modelToDto(product) ;
    }

    public ProductResponseDTO create(ProductRequestDTO productRequestDTO){
       Product product = this.productRepository.save(productRequestDTO.dtoToModel());

       return ProductResponseDTO.modelToDto(product);
    }

    public Product update(Long id, ProductPatchDTO productPatchDTO){
        Product product = search(id);

        if (productPatchDTO.name() != null){
            product.setName(productPatchDTO.name() );
        }

        if (productPatchDTO.price() != null){
            product.setPrice(productPatchDTO.price());
        }

        return productRepository.save(product);
    }

    public void delete(Long id){
        Product product = search(id);
        productRepository.delete(product);
    }

    private Product search(Long id){

        return this.productRepository
                .findById(id)
                .orElseThrow(() ->
                        new NotFoundException(
                                "Produto não encontrado"
                        ));
    }
}
