package com.Teach.ProjectSpring.repository;

import com.Teach.ProjectSpring.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByCreateDateBetween(
            LocalDateTime startDate,
            LocalDateTime endDate
    );
}
