package com.user.book_store.service;

import com.user.book_store.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    public BookDto mapToDto(Book book){
        BookDto bookDto = new BookDto();
        bookDto.setTitle(book.getTitle());
        bookDto.SetPrice(book.getPrice());
        bookDto.setAuthorId(book.getAthor().getId());
        return bookDto;
    }

    public BookDto createBook(BookDto bookDto){
        Author author = authorRepository.findById(bookDto.getAuthorId()).orElseTrow(
                ()->new ResourceNotFoundException("Author not found with id "+ bookDto.getAuthorId()));
        Book book = new Book();
        book.setTitle(bookDto.getTitle());
        book.setAuthor(author);
        book.setPrice(bookDto.getPrice());
        bookRepository.save(book);
        return bookDto;
    }

    public List<Book> getAllBooks(){
        return bookRepository.findALl();
    }

    public BookDto getBookById(long id){
        Book book = bookRepository.findById(id).orElseTrow(
                ()->new ResourceNotFoundException("No Book With Id: "+ id));
        return mapToDto(book);
    }

    public BookDto updateBook(long id, Book book){
        Book existingBook = bookRepository.findById(id).orElseThrow(
                ()-> new ResourceNotFoundException("No book with id: "+id));
        return mapToDto(book);
    }

    public void deleteBook(long id){
        Book book = bookRepository.findById(id).orElseThrow(
                ()-> new ResourceNotFoundException("No book with id: "+id));
        bookRepository.deleteById(id);
    }
}
