package com.sashi.bookMgmtSystem.controller;

import com.sashi.bookMgmtSystem.entity.BookModel;
import com.sashi.bookMgmtSystem.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/book")
public class BookController {
    @Autowired
    private BookService service;

    // CREATE
    @PostMapping
    public BookModel createBooks(@RequestBody BookModel book) {
        service.createBook(book);
        return book;
    }

    // READ ALL
    @GetMapping
    public List<BookModel> getAllBooks() {
        return service.getAllBooks();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public BookModel getBookById(@PathVariable String id) {
        return service.getBookById(id).orElse(null);
    }

    // UPDATE
    @PutMapping("/{id}")
    public BookModel updateBook(@PathVariable String id, @RequestBody BookModel book) {
        return service.updateBook(id, book);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable String id) {
        service.deleteBook(id);
        return "Book deleted successfully";
    }
}
