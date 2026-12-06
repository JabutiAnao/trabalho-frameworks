package com.example.biblioteca.service;

import com.example.biblioteca.model.Author;
import com.example.biblioteca.repository.AuthorRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
public class AuthorService {
    private final AuthorRepository repo;

    public AuthorService(AuthorRepository repo) { this.repo = repo; }

    public List<Author> list() { return repo.findAll(); }

    public Author create(Author a) { a.setId(null); return repo.save(a); }

    public void delete(Long id) {
        if (!repo.existsById(id))
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Autor não encontrado");
        try {
            repo.deleteById(id);
            repo.flush();
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Este autor possui livros cadastrados");
        }
    }
}
