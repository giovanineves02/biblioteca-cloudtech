package br.senai.cloudtech.biblioteca.service;

import br.senai.cloudtech.biblioteca.models.Livro;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Regras de negócio e armazenamento em memória do acervo.
 */
@Service
public class LivroService {

    private final Map<Long, Livro> livros = new ConcurrentHashMap<>();
    private final AtomicLong sequencia = new AtomicLong(0);

    public LivroService() {
        // Acervo inicial para demonstração
        cadastrar(new Livro(null, "Introdução à Programação", "João Silva", "Tech Books", 2022, "Tecnologia", "Disponível"));
        cadastrar(new Livro(null, "Redes de Computadores", "Carlos Mendes", "Net Books", 2021, "Redes", "Disponível"));
    }

    public List<Livro> listar() {
        List<Livro> lista = new ArrayList<>(livros.values());
        lista.sort(Comparator.comparing(Livro::getId));
        return lista;
    }

    public Optional<Livro> buscar(Long id) {
        return Optional.ofNullable(livros.get(id));
    }

    public Livro cadastrar(Livro livro) {
        livro.setId(sequencia.incrementAndGet());
        livros.put(livro.getId(), livro);
        return livro;
    }

    public Optional<Livro> alterar(Long id, Livro dados) {
        Livro existente = livros.get(id);
        if (existente == null) {
            return Optional.empty();
        }
        existente.setTitulo(dados.getTitulo());
        existente.setAutor(dados.getAutor());
        existente.setEditora(dados.getEditora());
        existente.setAno(dados.getAno());
        existente.setCategoria(dados.getCategoria());
        existente.setStatus(dados.getStatus());
        return Optional.of(existente);
    }

    public boolean remover(Long id) {
        return livros.remove(id) != null;
    }
}
