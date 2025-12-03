package com.molibrary.molibrary.controllers;

import com.molibrary.molibrary.models.User;
import com.molibrary.molibrary.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class RegisterController {

    @Autowired
    private UserService service;

    @GetMapping("/register")
    public String showForm(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String processRegister(@ModelAttribute User user, Model model) {
        String result = service.register(user);

        if (result.equals("success")) {
            model.addAttribute("message", "Registration successful!");
        } else {
            model.addAttribute("error", result);
        }

        return "register";
    }
}
