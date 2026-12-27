package com.wedn8.jpaProject.services;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import com.wedn8.jpaProject.schema.Product;
import com.wedn8.jpaProject.repos.ProductRepositry;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepositry productRepositry;

    public List<Product> getAllProducts() {    
        return productRepositry.findAll();
    }

    public Product getProductById(Long id) {
        return productRepositry.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    public List<Product> getProductsByCategory(String category) {
        return productRepositry.findByCategory(category);
    }

    public long getCountByCategory(String category) {
        return productRepositry.countByCategory(category);
    }

    public List<Product> getProductsPriceAbove(BigDecimal price) {
        return productRepositry.findByPriceGreaterThan(price);
    }

    public Product createProduct(Product product) {
        return productRepositry.save(product);
    }

    public Product updateProduct(Long id, Product product) {
        product.setId(id);
        return productRepositry.save(product);
    }

    public void deleteProductById(Long id) {
        productRepositry.deleteById(id);
    }
}
