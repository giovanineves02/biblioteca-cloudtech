package br.senai.cloudtech.biblioteca.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Página inicial, documentação dos endpoints e status da aplicação.
 */
@RestController
public class HomeController {

    @GetMapping("/")
    public Map<String, String> paginaInicial() {
        return Map.of("mensagem", "Bem-vindo ao sistema de gerenciamento da Biblioteca CloudTech Solutions");
    }

    @GetMapping("/documentacao")
    public Map<String, Object> documentacao() {
        Map<String, Object> resposta = new LinkedHashMap<>();
        resposta.put("endpoints", List.of(
                "/",
                "/livros",
                "/livros/cadastrar",
                "/livros/alterar/{id}",
                "/livros/{id}",
                "/documentacao"));
        resposta.put("detalhes", List.of(
                Map.of("metodo", "GET", "endpoint", "/", "descricao", "Exibir mensagem de boas-vindas"),
                Map.of("metodo", "GET", "endpoint", "/livros", "descricao", "Listar todos os livros"),
                Map.of("metodo", "GET", "endpoint", "/livros/{id}", "descricao", "Consultar um livro pelo ID (404 se não existir)"),
                Map.of("metodo", "POST", "endpoint", "/livros/cadastrar", "descricao", "Cadastrar um novo livro (201)"),
                Map.of("metodo", "PUT", "endpoint", "/livros/alterar/{id}", "descricao", "Atualizar informações de um livro (200)"),
                Map.of("metodo", "DELETE", "endpoint", "/livros/{id}", "descricao", "Remover um livro (204)"),
                Map.of("metodo", "GET", "endpoint", "/documentacao", "descricao", "Apresentar a documentação dos endpoints"),
                Map.of("metodo", "GET", "endpoint", "/status", "descricao", "Verificar se a aplicação está online")));
        return resposta;
    }

    @GetMapping("/status")
    public Map<String, String> status() {
        Map<String, String> resposta = new LinkedHashMap<>();
        resposta.put("status", "online");
        resposta.put("mensagem", "API da Biblioteca CloudTech em execução");
        return resposta;
    }
}
