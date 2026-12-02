# Biblioteca CloudTech Solutions — API REST

API REST em **Java 17 + Spring Boot 3** para gerenciar o acervo de livros de uma biblioteca: listar, consultar, cadastrar, alterar e remover livros por requisições HTTP.

Projeto da Situação de Aprendizagem *Backend, DevOps e Computação em Nuvem* — SENAI "Roberto Mange".

## Fluxo DevOps

```
Código (Git) → Push/PR no GitHub → GitHub Actions (build + testes JUnit 5/MockMvc + JAR) → Deploy na Railway
```

## Atributos do livro

| Campo | Descrição |
|---|---|
| `id` | código de identificação (gerado automaticamente) |
| `titulo` | título do livro |
| `autor` | nome do autor |
| `editora` | editora responsável |
| `ano` | ano de publicação |
| `categoria` | categoria do livro |
| `status` | `Disponível` ou `Emprestado` |

## Endpoints

| Método | Endpoint | Funcionalidade | Resposta |
|---|---|---|---|
| GET | `/` | Mensagem de boas-vindas | 200 |
| GET | `/livros` | Listar todos os livros | 200 |
| GET | `/livros/{id}` | Consultar um livro pelo ID | 200 / 404 |
| POST | `/livros/cadastrar` | Cadastrar um novo livro | 201 / 400 |
| PUT | `/livros/alterar/{id}` | Atualizar informações de um livro | 200 / 404 |
| DELETE | `/livros/{id}` | Remover um livro | 204 / 404 |
| GET | `/documentacao` | Documentação dos endpoints | 200 |
| GET | `/status` | Status da aplicação | 200 |

Exemplo de cadastro — `POST /livros/cadastrar`
```json
{
  "titulo": "Banco de Dados para Iniciantes",
  "autor": "Maria Souza",
  "editora": "EduTech",
  "ano": 2023,
  "categoria": "Informática",
  "status": "Disponível"
}
```

## Como executar

Requisitos: Java 17 e Maven.

```bash
mvn spring-boot:run   # http://localhost:8080
mvn test              # testes automatizados (JUnit 5 + MockMvc)
mvn package           # gera target/biblioteca-cloudtech.jar
```

## Testes manuais (Thunder Client)

Importe `tests/thunder-collection-biblioteca.json` e `tests/thunder-environment-biblioteca.json` no Thunder Client. Troque `baseUrl` pela URL pública da Railway para testar em produção.

> Os dados ficam em memória; ao reiniciar, a aplicação volta com os dois livros de exemplo.
