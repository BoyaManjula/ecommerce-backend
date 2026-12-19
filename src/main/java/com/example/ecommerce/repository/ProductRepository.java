package com.example.ecommerce.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ecommerce.entity.Product;

public interface ProductRepository extends JpaRepository<Product,String> {

	Optional<Product> findByProductIdAndCategory_CategoryId(String productId,String categoryId);
}
