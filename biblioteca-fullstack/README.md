# Biblioteca – Aplicação Full Stack

Sistema web para cadastrar livros e autores. Trabalho Final de Frameworks Web II (Unilavras).

- **Frontend:** React, React Router, Axios e Material UI
- **Backend:** Java 25, Spring Boot 4.1.3, Spring Data JPA, H2, Spring Security (JWT) e Swagger (springdoc)

## Integrantes
 - Otávio Sidnei dos Santos Andrade
 - João Lucas Rodrigues e Silva

## Vídeo de demonstração
- Link: https://unilavrasedu-my.sharepoint.com/:v:/g/personal/joaolucasrs_cv_sou_unilavras_edu_br/IQD9ztVPrXDeSI_M1QceQysmARrCzM99z3ul5ES3niN5vXw?nav=eyJyZWZlcnJhbEluZm8iOnsicmVmZXJyYWxBcHAiOiJPbmVEcml2ZUZvckJ1c2luZXNzIiwicmVmZXJyYWxBcHBQbGF0Zm9ybSI6IldlYiIsInJlZmVycmFsTW9kZSI6InZpZXciLCJyZWZlcnJhbFZpZXciOiJNeUZpbGVzTGlua0NvcHkifX0&e=4hugU5

## Deploy
## Deploy
- Aplicação configurada para execução local (conforme demonstrado no vídeo e nas instruções abaixo).

## Funcionalidades
- Cadastro e login de usuários (JWT). Todas as rotas de livros e autores exigem login.
- CRUD de livros (criar, listar com busca por título, ver detalhes, editar e excluir).
- Cadastro e exclusão de autores. Cada livro pertence a um autor (relação `Book` → `Author`).
- Indicadores de carregamento e mensagens de erro vindas da API.

## Como rodar localmente

### Backend (porta 8080)
Requisitos: Java 25 e Maven.
```bash
cd biblioteca-fullstack/backend
mvn spring-boot:run
```
Variáveis de ambiente opcionais:

| Variável | Para que serve | Padrão |
|---|---|---|
| `JWT_SECRET` | chave do token (mínimo 32 caracteres) | chave de desenvolvimento |
| `CORS_ORIGIN` | endereço do frontend liberado | `http://localhost:5173` |

Documentação da API: http://localhost:8080/swagger-ui/index.html

### Frontend (porta 5173)
Requisitos: Node.js 20+.
```bash
cd biblioteca-fullstack/frontend
npm install
npm run dev
```
Para apontar para outro backend, copie `.env.example` para `.env` e ajuste `VITE_API_URL`.

## Endpoints
| Método | Rota | Acesso |
|---|---|---|
| POST | `/auth/register`, `/auth/login` | público |
| GET/POST | `/books` | autenticado |
| GET/PUT/DELETE | `/books/{id}` | autenticado |
| GET/POST | `/authors` | autenticado |
| DELETE | `/authors/{id}` | autenticado |

> O banco H2 é em memória: os dados somem ao reiniciar o backend.
