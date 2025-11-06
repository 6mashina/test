package com.example.test.controller;

import com.example.test.config.PasswordEncoderConfig;
import com.example.test.model.User;
import com.example.test.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller

public class AuthController {


    @Autowired
    PasswordEncoderConfig passwordEncoderConfig;


    @Autowired
    private UserService userService;

    @GetMapping("/login")
    public ModelAndView login() {
        return new ModelAndView("login").addObject("user", new User());
    }


    @GetMapping("/register")
    public ModelAndView register() {
        return new ModelAndView("register").addObject("user", new User());
    }

    @PostMapping("/register")
    public String addUser(@ModelAttribute("user") @Valid User user, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            return "register";
        }

        try {
            userService.loadUserByUsername(user.getUsername());
            model.addAttribute("logError", "Username already exists");
            return "register";
        } catch (Exception e) {
            userService.createUser(user);
            return "redirect:/login";
        }
    }
}
