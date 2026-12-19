package com.example.ecommerce.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ecommerce.entity.Category;
import com.example.ecommerce.entity.Product;
import com.example.ecommerce.repository.CategoryRepository;
import com.example.ecommerce.repository.ProductRepository;

@Service
public class ProductService {
	
	@Autowired
	private ProductRepository productRepository;
	
	@Autowired
	private CategoryRepository categoryRepository;
	
	public Product saveProduct(String categoryId, Product product)
	{
		Category category=categoryRepository.findById(categoryId).orElseThrow(()-> new RuntimeException("Category not Found"));
	    product.setCategory(category);
	    
	    return productRepository.save(product);
	
	}
	
	public List<Product> gatAllProducts(){
		
		return productRepository.findAll();
	}
	
	public List<Product> getProductsByCategory(String categoryId){
		return productRepository.findAll().stream().filter(p->p.getCategory().getCategoryId().equals(categoryId)).toList();
  }
	public Product getProductById(String categoryId,String productId) {
		return productRepository.findByProductIdAndCategory_CategoryId(productId,
				categoryId).orElseThrow(()->new RuntimeException("Product not found"));
	}
	
	public Product updateProduct(String categoryId,String productId, Product product) {
		Product existing=productRepository.findByProductIdAndCategory_CategoryId(productId, categoryId).orElseThrow(()->new RuntimeException("product not found"));
		existing.setProductName(product.getProductName());
		existing.setImageUrl(product.getImageUrl());
		existing.setPrice(product.getPrice());
		
		return productRepository.save(existing);
	}
	
	public String deleteProduct(String categoryId,String productId) {
		Product product=productRepository.findByProductIdAndCategory_CategoryId(productId, categoryId).orElseThrow(()->new RuntimeException("Product not found"));
		productRepository.delete(product);
		
		return "Product deleted successfully";
				
	}

}
