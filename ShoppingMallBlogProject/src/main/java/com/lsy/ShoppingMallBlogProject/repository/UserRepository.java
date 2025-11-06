package com.lsy.ShoppingMallBlogProject.repository;

import com.lsy.ShoppingMallBlogProject.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
  Optional<User> findByUsername(String username);
}
