package com.wedn8.jpaProject.Controllers;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wedn8.jpaProject.services.ProductService;

import lombok.RequiredArgsConstructor;

import com.wedn8.jpaProject.schema.Product;

@RestController 
@RequiredArgsConstructor
@RequestMapping("/api/v1/products")
public class ProductController {
    
    private final ProductService productService;

    
    @GetMapping
    public List<Product> getAllProducts()
    {
        return productService.getAllProducts();
    }

    @PostMapping
    public Product createProduct(@RequestBody Product p1)   
    {
        return  productService.createProduct(p1);
    }

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    @GetMapping("/category/{category}")
    public List<Product> getProductsByCategory(@PathVariable String category) {
        return productService.getProductsByCategory(category);
    }

    @GetMapping("/category/{category}/count")
    public long getCountByCategory(@PathVariable String category) {
        return productService.getCountByCategory(category);
    }

    @GetMapping("/price-above/{price}")
    public List<Product> getProductsPriceAbove(@PathVariable BigDecimal price) {
        return productService.getProductsPriceAbove(price);
    }

    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id, @RequestBody Product product) {
        return productService.updateProduct(id, product);
    }

    @DeleteMapping("/{id}")
    public void deleteProductById(@PathVariable Long id) {
        productService.deleteProductById(id);
    }
}
