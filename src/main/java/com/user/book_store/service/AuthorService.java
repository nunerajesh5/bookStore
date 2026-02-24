package com.user.book_store.service;

import com.user.book_store.entity.Author;
import com.user.book_store.repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorService {

    @Autowired
    private AuthorRepository authorRepository;

    public Author createObject(Author author) {
        return authorRepository.save(author);
    }

    public List<Author> getAllAuthors(){
        return authorRepository.findAll();
    }

    public Author getAuthorById(long id) {
        Author author = authorRepository.findById(id).orElseThrow(
                ()->new ResourceNotFoundException("Author not found with id " + id));
        return author;
    }

    public Author updateAuthor(Author author, long id) {
    }

    public void deleteAuthor(long id) {

    }
}
