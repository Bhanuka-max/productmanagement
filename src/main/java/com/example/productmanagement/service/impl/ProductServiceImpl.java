package com.example.productmanagement.service.impl;

import com.example.productmanagement.dto.ProductDTO;
import com.example.productmanagement.model.Product;
import com.example.productmanagement.repository.ProductRepository;
import com.example.productmanagement.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {
    
    @Autowired
    private ProductRepository productRepository;
    
    @Override
    public Product addProduct(ProductDTO productDTO) {
        // Check if product with same name already exists
        Optional<Product> existingProduct = productRepository.findByProductNameIgnoreCase(productDTO.getProductName());
        if (existingProduct.isPresent()) {
            throw new RuntimeException("Product with name '" + productDTO.getProductName() + "' already exists");
        }
        
        // Convert DTO to Entity
        Product product = new Product();
        product.setProductName(productDTO.getProductName());
        product.setCategory(productDTO.getCategory());
        product.setPrice(productDTO.getPrice());
        product.setQuantity(productDTO.getQuantity());
        
        return productRepository.save(product);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Product> searchProducts(String name) {
        return productRepository.findByProductNameContainingIgnoreCase(name);
    }
    
    @Override
    public void deleteProductByName(String name) {
        Product product = productRepository.findByProductNameIgnoreCase(name)
                .orElseThrow(() -> new RuntimeException("Product not found with name: " + name));
        productRepository.delete(product);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Product> getProductsByCategory(String category) {
        return productRepository.findByCategoryIgnoreCase(category);
    }
    
    @Override
    public Product updateProduct(String productName, ProductDTO productDTO) {
        Product existingProduct = productRepository.findByProductNameIgnoreCase(productName)
                .orElseThrow(() -> new RuntimeException("Product not found with name: " + productName));
        
        // Update fields
        existingProduct.setProductName(productDTO.getProductName());
        existingProduct.setCategory(productDTO.getCategory());
        existingProduct.setPrice(productDTO.getPrice());
        existingProduct.setQuantity(productDTO.getQuantity());
        
        return productRepository.save(existingProduct);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Product getProductByName(String productName) {
        return productRepository.findByProductNameIgnoreCase(productName)
                .orElseThrow(() -> new RuntimeException("Product not found with name: " + productName));
    }
}