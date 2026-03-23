package com.bn.ex4.services;

import com.bn.ex4.models.AutorModel;
import com.bn.ex4.repositories.AutorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AutorService {

    private final AutorRepository repository;

    public AutorService(AutorRepository repository) {
        this.repository = repository;
    }

    public AutorModel criarAutor(AutorModel autor) {
        return repository.save(autor);
    }

    public List<AutorModel> findAll() {
        return repository.findAll();
    }

    public AutorModel buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void deletarAutor(Long id) {
        repository.deleteById(id);
    }
}