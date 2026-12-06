package com.example.biblioteca.service;

import com.example.biblioteca.model.Author;
import com.example.biblioteca.model.Book;
import com.example.biblioteca.repository.AuthorRepository;
import com.example.biblioteca.repository.BookRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
public class BookService {
    private final BookRepository books;
    private final AuthorRepository authors;

    public BookService(BookRepository books, AuthorRepository authors) {
        this.books = books;
        this.authors = authors;
    }

    public List<Book> list(String q) {
        return (q == null || q.isBlank()) ? books.findAll() : books.findByTitleContainingIgnoreCase(q);
    }

    public Book get(Long id) {
        return books.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Livro não encontrado"));
    }

    public Book create(Book b) {
        b.setId(null);
        b.setAuthor(resolveAuthor(b.getAuthor()));
        return books.save(b);
    }

    public Book update(Long id, Book data) {
        Book b = get(id);
        b.setTitle(data.getTitle());
        b.setPublicationYear(data.getPublicationYear());
        b.setAuthor(resolveAuthor(data.getAuthor()));
        return books.save(b);
    }

    public void delete(Long id) {
        get(id);
        books.deleteById(id);
    }

    private Author resolveAuthor(Author a) {
        if (a == null || a.getId() == null) return null;
        return authors.findById(a.getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Autor inexistente"));
    }
}
