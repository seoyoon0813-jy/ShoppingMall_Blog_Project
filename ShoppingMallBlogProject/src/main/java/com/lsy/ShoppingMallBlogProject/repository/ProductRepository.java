package com.lsy.ShoppingMallBlogProject.repository;

import com.lsy.ShoppingMallBlogProject.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {

}
