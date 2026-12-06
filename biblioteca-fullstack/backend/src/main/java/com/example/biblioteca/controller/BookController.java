package com.example.biblioteca.controller;

import com.example.biblioteca.model.Book;
import com.example.biblioteca.service.BookService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/books")
@Tag(name = "Livros", description = "Cadastro e consulta de livros")
@SecurityRequirement(name = "bearerAuth")
public class BookController {
    private final BookService service;

    public BookController(BookService service) { this.service = service; }

    @GetMapping
    @Operation(summary = "Listar livros", description = "Retorna todos os livros. Use ?q= para filtrar pelo título.")
    @ApiResponse(responseCode = "200", description = "Lista retornada")
    public List<Book> list(@Parameter(description = "Trecho do título", example = "dom") @RequestParam(required = false) String q) {
        return service.list(q);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consultar livro por ID")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Livro encontrado"),
        @ApiResponse(responseCode = "404", description = "Livro não encontrado")
    })
    public Book get(@PathVariable Long id) { return service.get(id); }

    @PostMapping
    @Operation(summary = "Cadastrar livro", description = "Informe título, ano e o autor como {\"id\": 1}.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Livro cadastrado"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos")
    })
    public Book create(@Valid @RequestBody Book book) { return service.create(book); }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar livro")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Livro atualizado"),
        @ApiResponse(responseCode = "404", description = "Livro não encontrado")
    })
    public Book update(@PathVariable Long id, @Valid @RequestBody Book book) { return service.update(id, book); }

    @DeleteMapping("/{id}")
    @Operation(summary = "Excluir livro")
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Livro excluído"),
        @ApiResponse(responseCode = "404", description = "Livro não encontrado")
    })
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
