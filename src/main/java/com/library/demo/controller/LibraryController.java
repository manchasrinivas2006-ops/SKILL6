package com.library.demo.controller;

import com.library.demo.model.Book;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
public class LibraryController {

    // In-memory list to store books added via /addbook
    private List<Book> addedBooks = new ArrayList<>();

    // Task 2: GET /welcome - returns a welcome message
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to the Online Library System!";
    }

    // Task 3: GET /count - returns total number of books (integer)
    @GetMapping("/count")
    public int count() {
        return 120; // sample total book count
    }

    // Task 4: GET /price - returns a sample book price as double
    @GetMapping("/price")
    public double price() {
        return 499.99; // sample book price
    }

    
    @GetMapping("/books")
    public List<String> getAllBooks() {
        return Arrays.asList(
            "The Pragmatic Programmer",
            "Clean Code",
            "Head First Java",
            "Effective Java",
            "Spring in Action"
        );
    }

    
    @GetMapping("/books/{id}")
    public Book getBookById(@PathVariable int id) {
        // Sample book details based on ID
        List<Book> sampleBooks = Arrays.asList(
            new Book("The Pragmatic Programmer", "Andrew Hunt", 599.00),
            new Book("Clean Code", "Robert C. Martin", 499.00),
            new Book("Head First Java", "Kathy Sierra", 399.00),
            new Book("Effective Java", "Joshua Bloch", 549.00),
            new Book("Spring in Action", "Craig Walls", 649.00)
        );

        if (id >= 1 && id <= sampleBooks.size()) {
            return sampleBooks.get(id - 1);
        } else {
            return new Book("Unknown Book", "Unknown Author", 0.0);
        }
    }

    
    @GetMapping("/search")
    public String searchBook(@RequestParam String title) {
        return "Search result for book titled: \"" + title + "\"";
    }

    
    @GetMapping("/author/{name}")
    public String getAuthor(@PathVariable String name) {
        return "Books authored by: " + name;
    }

    
    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book) {
        addedBooks.add(book);
        return "Book added successfully: " + book.getTitle() + " by " + book.getAuthor();
    }

    
    @GetMapping("/viewbooks")
    public List<Book> viewBooks() {
        return addedBooks;
    }
}
