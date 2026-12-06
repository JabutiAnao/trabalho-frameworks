package com.example.biblioteca.controller;

import com.example.biblioteca.dto.AuthRequest;
import com.example.biblioteca.dto.TokenResponse;
import com.example.biblioteca.model.AppUser;
import com.example.biblioteca.repository.UserRepository;
import com.example.biblioteca.security.JwtService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/auth")
@Tag(name = "Autenticação", description = "Cadastro e login de usuários (retornam um token JWT)")
public class AuthController {
    private final UserRepository users;
    private final PasswordEncoder encoder;
    private final JwtService jwt;

    public AuthController(UserRepository users, PasswordEncoder encoder, JwtService jwt) {
        this.users = users;
        this.encoder = encoder;
        this.jwt = jwt;
    }

    @PostMapping("/register")
    @Operation(summary = "Criar conta", description = "Cadastra um usuário e já retorna o token JWT.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Conta criada"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
        @ApiResponse(responseCode = "409", description = "Usuário já existe")
    })
    public TokenResponse register(@Valid @RequestBody AuthRequest req) {
        if (users.existsByUsername(req.username()))
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Este usuário já existe");
        AppUser u = new AppUser();
        u.setUsername(req.username());
        u.setPassword(encoder.encode(req.password()));
        users.save(u);
        return new TokenResponse(jwt.generate(u.getUsername()), u.getUsername());
    }

    @PostMapping("/login")
    @Operation(summary = "Entrar", description = "Valida usuário e senha e retorna o token JWT.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Login realizado"),
        @ApiResponse(responseCode = "401", description = "Usuário ou senha incorretos")
    })
    public TokenResponse login(@Valid @RequestBody AuthRequest req) {
        AppUser u = users.findByUsername(req.username())
                .filter(x -> encoder.matches(req.password(), x.getPassword()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Usuário ou senha incorretos"));
        return new TokenResponse(jwt.generate(u.getUsername()), u.getUsername());
    }
}
