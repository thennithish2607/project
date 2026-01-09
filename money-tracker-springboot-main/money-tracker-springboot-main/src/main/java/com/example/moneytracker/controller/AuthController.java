package com.example.moneytracker.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.beans.factory.annotation.Autowired;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;
import com.example.moneytracker.model.User;
import com.example.moneytracker.service.UserService;

@Controller
public class AuthController {

 @Autowired
 UserService service;

 @GetMapping("/login")
 public String login(){return "login";}

 @PostMapping("/login")
 public String doLogin(@RequestParam String username,@RequestParam String password,
                       HttpSession session,Model model){
  User u=service.login(username,password);
  if(u==null){
   model.addAttribute("error","Invalid credentials");
   return "login";
  }
  session.setAttribute("user",u);
  return "redirect:/dashboard";
 }

 @GetMapping("/signup")
 public String signup(Model model){
  model.addAttribute("user",new User());
  return "signup";
 }

 @PostMapping("/signup")
 public String doSignup(@Valid User user, BindingResult result){
  if(result.hasErrors()) return "signup";
  service.save(user);
  return "redirect:/login";
 }

 @GetMapping("/logout")
 public String logout(HttpSession session){
  session.invalidate();
  return "redirect:/login";
 }
}