package br.senai.cloudtech.biblioteca.controller;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.greaterThanOrEqualTo;
import static org.hamcrest.Matchers.hasItems;
import static org.hamcrest.Matchers.notNullValue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Testes automatizados dos endpoints da Biblioteca com JUnit 5 e MockMvc.
 */
@SpringBootTest
@AutoConfigureMockMvc
class LivroControllerTest {

    @Autowired
    private MockMvc mockMvc;

    // 1. Página inicial
    @Test
    @DisplayName("1. GET / deve retornar HTTP 200 e mensagem de boas-vindas")
    void paginaInicial() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.mensagem")
                        .value("Bem-vindo ao sistema de gerenciamento da Biblioteca CloudTech Solutions"));
    }

    // 2. Listagem de livros
    @Test
    @DisplayName("2. GET /livros deve retornar lista de livros e HTTP 200")
    void listarLivros() throws Exception {
        mockMvc.perform(get("/livros"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()", greaterThanOrEqualTo(2)))
                .andExpect(jsonPath("$[0].titulo").value("Introdução à Programação"));
    }

    // 3. Cadastro
    @Test
    @DisplayName("3. POST /livros/cadastrar deve cadastrar livro e retornar HTTP 201")
    void cadastrarLivro() throws Exception {
        mockMvc.perform(post("/livros/cadastrar")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "titulo": "Banco de Dados para Iniciantes",
                                  "autor": "Maria Souza",
                                  "editora": "EduTech",
                                  "ano": 2023,
                                  "categoria": "Informática",
                                  "status": "Disponível"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id", notNullValue()))
                .andExpect(jsonPath("$.titulo").value("Banco de Dados para Iniciantes"))
                .andExpect(jsonPath("$.status").value("Disponível"));
    }

    @Test
    @DisplayName("3b. POST /livros/cadastrar com dados inválidos deve retornar HTTP 400")
    void cadastrarLivroInvalido() throws Exception {
        mockMvc.perform(post("/livros/cadastrar")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"titulo\": \"\", \"status\": \"Perdido\"}"))
                .andExpect(status().isBadRequest());
    }

    // 4. Consulta por ID
    @Test
    @DisplayName("4. GET /livros/{id} deve retornar os dados do livro solicitado")
    void buscarPorId() throws Exception {
        mockMvc.perform(get("/livros/2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(2))
                .andExpect(jsonPath("$.titulo").value("Redes de Computadores"))
                .andExpect(jsonPath("$.autor").value("Carlos Mendes"));
    }

    // 5. Atualização
    @Test
    @DisplayName("5. PUT /livros/alterar/{id} deve atualizar o livro e retornar HTTP 200")
    void alterarLivro() throws Exception {
        String resposta = mockMvc.perform(post("/livros/cadastrar")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "titulo": "Banco de Dados para Iniciantes",
                                  "autor": "Maria Souza",
                                  "editora": "EduTech",
                                  "ano": 2023,
                                  "categoria": "Informática",
                                  "status": "Disponível"
                                }
                                """))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();
        String id = resposta.replaceAll(".*\"id\":(\\d+).*", "$1");

        mockMvc.perform(put("/livros/alterar/" + id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "titulo": "Banco de Dados Essencial",
                                  "autor": "Maria Souza",
                                  "editora": "EduTech",
                                  "ano": 2024,
                                  "categoria": "Banco de Dados",
                                  "status": "Emprestado"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.titulo").value("Banco de Dados Essencial"))
                .andExpect(jsonPath("$.ano").value(2024))
                .andExpect(jsonPath("$.status").value("Emprestado"));

        mockMvc.perform(get("/livros/" + id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.titulo").value("Banco de Dados Essencial"));
    }

    // 6. Livro inexistente
    @Test
    @DisplayName("6. GET /livros/{id} inexistente deve retornar HTTP 404")
    void livroInexistente() throws Exception {
        mockMvc.perform(get("/livros/9999"))
                .andExpect(status().isNotFound());
    }

    // 7. Documentação
    @Test
    @DisplayName("7. GET /documentacao deve retornar a lista de endpoints")
    void documentacao() throws Exception {
        mockMvc.perform(get("/documentacao"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.endpoints", hasItems(
                        "/", "/livros", "/livros/cadastrar", "/livros/alterar/{id}", "/livros/{id}", "/documentacao")));
    }
}
