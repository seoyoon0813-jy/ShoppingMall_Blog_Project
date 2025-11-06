package com.lsy.ShoppingMallBlogProject.controller;

import org.springframework.ui.Model;
import com.lsy.ShoppingMallBlogProject.domain.Product;
import com.lsy.ShoppingMallBlogProject.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ProductController {

  private final ProductService productService;

  public ProductController(ProductService productService) {
    this.productService = productService;
  }

  @GetMapping("/products")
  public String productList(Model model) {
    model.addAttribute("products", productService.findAll());
    return "product-list";
  }

  @GetMapping("/products/new")
  public String newProductForm() {
    return "product-form";
  }

  @PostMapping("/products")
  public String createProduct(Product product) {
    productService.save(product);
    return "redirect:/products";
  }
}
