package com.lsy.ShoppingMallBlogProject.service;

import com.lsy.ShoppingMallBlogProject.domain.User;
import com.lsy.ShoppingMallBlogProject.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {
  private final UserRepository userRepository;
  public UserService(UserRepository userRepository) { this.userRepository = userRepository; }
  public User register(User user) { return userRepository.save(user); }
}

