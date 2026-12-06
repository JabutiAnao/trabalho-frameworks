package com.example.biblioteca.controller;

import com.example.biblioteca.model.Author;
import com.example.biblioteca.service.AuthorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/authors")
@Tag(name = "Autores", description = "Cadastro de autores")
@SecurityRequirement(name = "bearerAuth")
public class AuthorController {
    private final AuthorService service;

    public AuthorController(AuthorService service) { this.service = service; }

    @GetMapping
    @Operation(summary = "Listar autores")
    @ApiResponse(responseCode = "200", description = "Lista retornada")
    public List<Author> list() { return service.list(); }

    @PostMapping
    @Operation(summary = "Cadastrar autor")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Autor cadastrado"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos")
    })
    public Author create(@Valid @RequestBody Author author) { return service.create(author); }

    @DeleteMapping("/{id}")
    @Operation(summary = "Excluir autor", description = "Só é possível excluir autores sem livros cadastrados.")
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Autor excluído"),
        @ApiResponse(responseCode = "404", description = "Autor não encontrado"),
        @ApiResponse(responseCode = "409", description = "Autor possui livros")
    })
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
