package com.molibrary.molibrary.controllers;

import com.molibrary.molibrary.models.User;
import com.molibrary.molibrary.services.UserService;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class LoginController {

    @Autowired
    private UserService service;

    @GetMapping("/login")
    public String showLogin() {
        return "login";
    }

    @PostMapping("/login")
    public String processLogin(@RequestParam String email,
            @RequestParam String password,
            Model model,
            HttpSession session) {

        User user = service.login(email, password);

        if (user == null) {
            model.addAttribute("error", "Invalid email or password!");
            return "login";
        }

        session.setAttribute("user", user);

        return "redirect:/dashboard";
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");

        if (user == null)
            return "redirect:/login";

        // molib00<dbid>
        String userId = "molib00" + user.getId();

        // molibrary00<last 3 digits of mobile>
        String mobile = user.getMobile();
        String last3 = mobile.length() >= 3 ? mobile.substring(mobile.length() - 3) : mobile;
        String authId = "molibrary00" + last3;

        model.addAttribute("user", user);
        model.addAttribute("userId", userId);
        model.addAttribute("authId", authId);

        return "dashboard";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
