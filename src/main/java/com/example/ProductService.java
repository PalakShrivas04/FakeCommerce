package com.example.FakeCommerce.services;

import com.example.FakeCommerce.repositories.ProductRepository;

import java.util.*;

import org.springframework.data.repository.support.Repositories;
import org.springframework.stereotype.Service;

import com.example.FakeCommerce.schema.Category;
import com.example.FakeCommerce.schema.Product;
import com.example.dtos.CreateProductRequestDto;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryService categoryService;

    public List<Product> getAllProducts() {
        return productRepository.findAll();   
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    public Product createProduct(CreateProductRequestDto requestDto) {
        Category category = categoryService.getCategoryById(requestDto.getCategoryId());
        
        Product newProduct = Product.builder()
                .title(requestDto.getTitle())
                .description(requestDto.getDescription())
                .image(requestDto.getImage())
                .price(requestDto.getPrice())
                .category(category)
                .rating(requestDto.getRating())
                .build();

        return productRepository.save(newProduct); //this will save the product to the DB

    }
    
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    public List<Product> getProductsByCategory(String category) {
        return productRepository.findByCategory(category);
    }


    public List<String> getAllCategories(){
        return productRepository.findAllCategories();
    }
}
