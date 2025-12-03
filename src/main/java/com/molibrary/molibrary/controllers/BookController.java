package com.molibrary.molibrary.controllers;

import com.molibrary.molibrary.services.BookService;
import org.springframework.ui.Model;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class BookController {

    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    @GetMapping("/books")
    public String viewBooks(Model model) {
        model.addAttribute("bookList", service.getAllBooks());
        return "books";
    }
}
