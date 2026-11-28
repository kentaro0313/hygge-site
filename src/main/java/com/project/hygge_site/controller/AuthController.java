package com.project.hygge_site.controller;

import com.project.hygge_site.entity.User;
import com.project.hygge_site.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

  private final UserService userService;

  public AuthController(UserService userService){
    this.userService = userService;
  }

  //ユーザー画面
  @GetMapping("/register")
  public String showRegisterForm(Model model){
    model.addAttribute("user", new User());
    return "register";
  }

  //ユーザー登録処理
  @PostMapping("/register")
  public String register(@ModelAttribute User user, Model model){

    try{
      userService.registerUser(user);
      return "redirect:/login?registered";
    }catch(IllegalArgumentException e){
      model.addAttribute("error", e.getMessage());
      return "register";
    }
  }

  //ログイン画面
  @GetMapping("/login")
  public String showLoginForm(){
    return "login";
  }
}
