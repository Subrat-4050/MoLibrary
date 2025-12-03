package com.molibrary.molibrary.repositories;

import com.molibrary.molibrary.models.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
}
