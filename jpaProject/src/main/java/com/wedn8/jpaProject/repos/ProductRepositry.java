package com.wedn8.jpaProject.repos;
import java.math.BigDecimal;
import java.util.List;

import com.wedn8.jpaProject.schema.Product;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepositry extends JpaRepository<Product , Long> {

    List<Product> findByCategory(String category);

    long countByCategory(String category);

    List<Product> findByPriceGreaterThan(BigDecimal price);

}
