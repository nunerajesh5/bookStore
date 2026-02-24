package com.user.book_store.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.awt.print.Book;
import java.util.List;

@RestController
@RequestMapping("/api/book")
public class BookController {

    @Autowired
    private BookService bookService;

    @PostMapping
    public BookDto createBook(@RequestBody BookDto bookDto){
        return bookService.createBook(bookDto);
    }

    @GetMapping
    public List<Book> getALlBooks(){
        return bookService.getALlBooks();
    }

    @GetMapping("/{id}")
    public BookDto getBookById(@PathVariable long id){
        return bookService.getBookById(id);
    }

    @PutMapping("/{id")
    public BookDto updateBook(@PathVariable long id, @RequestBody Book book){
        return bookService.updateBook(id, book);
    }

    @DeleteMapping("/{id}")
    public void deleteBook(@pathVariable long id){
        bookService.deleteBook(id);
    }
}
