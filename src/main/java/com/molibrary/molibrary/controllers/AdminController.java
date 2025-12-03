package com.molibrary.molibrary.controllers;

import com.molibrary.molibrary.models.Book;
import com.molibrary.molibrary.services.AdminService;
import com.molibrary.molibrary.services.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final AdminService adminService;
    private final BookService bookService;

    public AdminController(AdminService adminService, BookService bookService) {
        this.adminService = adminService;
        this.bookService = bookService;
    }

    // ======================
    // Admin Login
    // ======================
    @GetMapping("/login")
    public String loginForm() {
        return "admin-login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        Model model) {
        if(adminService.authenticate(username, password)) {
            return "redirect:/admin/dashboard";
        } else {
            model.addAttribute("error", "Invalid credentials");
            return "admin-login";
        }
    }

    // ======================
    // Admin Dashboard
    // ======================
    @GetMapping("/dashboard")
public String dashboard(Model model) {
    model.addAttribute("totalBooks", bookService.getAllBooks().size());
    model.addAttribute("activeUsers", 85000); // example
    model.addAttribute("pendingRequests", 15); // example
    model.addAttribute("allBooks", bookService.getAllBooks()); // <-- must match template
    model.addAttribute("book", new Book()); // for the add-book form
    return "admin-dashboard"; // Thymeleaf template
}

    // ======================
    // Add Book
    // ======================
    @GetMapping("/add-book")
    public String addBookForm(Model model) {
        model.addAttribute("book", new Book());
        return "add-book";
    }

    @PostMapping("/add-book")
    public String saveBook(@ModelAttribute Book book) {
        bookService.saveBook(book); // persist to DB
        return "redirect:/admin/dashboard";
    }
}
