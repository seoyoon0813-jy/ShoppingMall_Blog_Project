package com.lsy.ShoppingMallBlogProject.controller;

import com.lsy.ShoppingMallBlogProject.domain.User;
import com.lsy.ShoppingMallBlogProject.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

  private final UserRepository userRepository;

  public LoginController(UserRepository userRepository) {
    this.userRepository = userRepository;
  }

  @GetMapping("/login")
  public String loginForm() {
    return "login";
  }

  @PostMapping("/login")
  public String login(@RequestParam String username,
                      @RequestParam String password,
                      HttpSession session) {

    User user = userRepository.findByUsername(username)
        .orElse(null);

    if (user == null || !user.getPassword().equals(password)) {
      return "redirect:/login?error";
    }

    session.setAttribute("loginUser", user);
    return "redirect:/";
  }

  @GetMapping("/logout")
  public String logout(HttpSession session) {
    session.invalidate();
    return "redirect:/";
  }
}