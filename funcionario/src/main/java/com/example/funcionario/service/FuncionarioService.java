package com.example.funcionario.service;
import com.example.funcionario.controller.FuncionarioController;
import com.example.funcionario.model.Funcionario;
import com.example.funcionario.repository.FuncionarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PutMapping;

import java.util.*;


@Service
public class FuncionarioService {

    private final FuncionarioRepository Frepository;

    public FuncionarioService(FuncionarioRepository repository) {
        this.Frepository = repository;
    }

    public Funcionario salvar(Funcionario funcionario) {
        return Frepository.save(funcionario);
    }

    public Funcionario buscar(Long id) {
        return Frepository.findById(id).orElseThrow(() -> new RuntimeException("Funcionário não encontrado"));
    }

    public List<Funcionario> listar() {
        return Frepository.findAll();
    }

    public void excluir(Long id) {
        Frepository.deleteById(id);
    }

    public List<Funcionario> buscarPorNome(String nome) {
        return Frepository.findByNomeContainingIgnoreCase(nome);
    }
}


