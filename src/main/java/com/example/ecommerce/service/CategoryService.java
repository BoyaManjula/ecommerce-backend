package com.example.ecommerce.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ecommerce.entity.Category;
import com.example.ecommerce.repository.CategoryRepository;

@Service
public class CategoryService {
	@Autowired
	
	private CategoryRepository categoryRepository;
	
	public Category saveCategory(Category category) {
		
		return categoryRepository.save(category);
	}
	
	public List<Category>  getAllCategories(){
		return categoryRepository.findAll()
;	}
	
	public Category getCategoryById(String categoryId) {
		return categoryRepository.findById(categoryId).orElseThrow(()->new RuntimeException("Category Not Found"));
	}
	
	public Category updateCategory(String categoryId,Category category) {
		Category existing=categoryRepository.findById(categoryId).orElseThrow(()->new RuntimeException("Category not found"));
		
		existing.setCategoryName(category.getCategoryName());
		
		return categoryRepository.save(existing);
	}
	
	public String deleteCategory(String categoryId) {
		Category category=categoryRepository.findById(categoryId).orElseThrow(()->new RuntimeException("Category not found"));
		
		categoryRepository.delete(category);
		
		return"category deleted successfully";
	}

}
