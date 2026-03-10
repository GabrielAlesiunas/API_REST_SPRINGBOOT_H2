package com.facens.biblioteca_api.service;

import org.springframework.stereotype.Service;
import com.facens.biblioteca_api.repository.LivroRepository;
import com.facens.biblioteca_api.model.Livro;

import java.time.LocalDate;
import java.util.List;

@Service
public class LivroService {

    private final LivroRepository repository;

    public LivroService(LivroRepository repository) {
        this.repository = repository;
    }

    public List<Livro> listar() {
        return repository.findAll();
    }

    public Livro buscarPorId(Long id) {
        return repository.findById(id).orElseThrow();
    }

    public Livro salvar(Livro livro) {
        return repository.save(livro);
    }

    public Livro atualizar(Long id, Livro livro) {
        Livro existente = buscarPorId(id);

        existente.setTitulo(livro.getTitulo());
        existente.setAutor(livro.getAutor());

        return repository.save(existente);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }

    public Livro emprestar(Long id) {
        Livro livro = buscarPorId(id);

        if (livro.getEmprestado()) {
            throw new RuntimeException("Livro já está emprestado");
        }

        livro.setEmprestado(true);
        livro.setDataEmprestimo(LocalDate.now());

        return repository.save(livro);
    }

    public Livro devolver(Long id) {
        Livro livro = buscarPorId(id);

        if (!livro.getEmprestado()) {
            throw new RuntimeException("Livro não está emprestado");
        }

        livro.setEmprestado(false);
        livro.setDataEmprestimo(null);

        return repository.save(livro);
    }
}