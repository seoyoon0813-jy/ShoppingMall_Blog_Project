package com.lsy.ShoppingMallBlogProject.controller;

import com.lsy.ShoppingMallBlogProject.domain.User;
import com.lsy.ShoppingMallBlogProject.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class UserController {
  private final UserService userService;
  public UserController(UserService userService) { this.userService = userService; }

  @GetMapping("/register")
  public String registerForm() { return "register"; }

  @PostMapping("/register")
  public String register(User user) {
    userService.register(user);
    return "redirect:/register?success";
  }
}

