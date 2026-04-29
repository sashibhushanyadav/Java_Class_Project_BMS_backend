package com.sashi.bookMgmtSystem.service;

import com.sashi.bookMgmtSystem.entity.BookModel;
import com.sashi.bookMgmtSystem.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    @Autowired
    private BookRepository repository;

    public void createBook(BookModel book) {
        repository.save(book);
    }

    public List<BookModel> getAllBooks() {
        return repository.findAll();
    }

    public Optional<BookModel> getBookById(String id) {
        return repository.findById(id);
    }

    public BookModel updateBook(String id, BookModel bookDetails) {
        BookModel book = repository.findById(id).orElseThrow();
        book.setTitle(bookDetails.getTitle());
        book.setAuthor(bookDetails.getAuthor());
        book.setPrice(bookDetails.getPrice());
        return repository.save(book);
    }

    public void deleteBook(String id) {
        repository.deleteById(id);
    }
}
