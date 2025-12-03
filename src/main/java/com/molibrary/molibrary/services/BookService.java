package com.molibrary.molibrary.services;

import com.molibrary.molibrary.models.Book;
import com.molibrary.molibrary.repositories.BookRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BookService {

    private final BookRepository repo;

    public BookService(BookRepository repo) {
        this.repo = repo;
    }

    public List<Book> getAllBooks() {
        return repo.findAll();
    }

    // Add this method
    public void saveBook(Book book) {
        repo.save(book);
    }
}
