
package com.example.ecommerce.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

import com.example.ecommerce.entity.Product;
import com.example.ecommerce.service.ProductService;

@RestController
@RequestMapping("/categories/{categoryId}/products")
@CrossOrigin(origins = "http://localhost:5173")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping
    public Product saveProduct(
            @PathVariable String categoryId,
            @RequestBody Product product) {
        return productService.saveProduct(categoryId, product);
    }

    @GetMapping
    public List<Product> getProductsByCategory(
            @PathVariable String categoryId) {
        return productService.getProductsByCategory(categoryId);
    }

    @GetMapping("/{productId}")
    public Product getProductById(
            @PathVariable String categoryId,
            @PathVariable String productId) {
        return productService.getProductById(categoryId, productId);
    }

    @PutMapping("/{productId}")
    public Product updateProduct(
            @PathVariable String categoryId,
            @PathVariable String productId,
            @RequestBody Product product) {
        return productService.updateProduct(categoryId, productId, product);
    }

    @DeleteMapping("/{productId}")
    public String deleteProduct(
            @PathVariable String categoryId,
            @PathVariable String productId) {
        return productService.deleteProduct(categoryId, productId);
    }
}
