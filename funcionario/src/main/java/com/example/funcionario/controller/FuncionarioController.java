package com.example.funcionario.controller;


import com.example.funcionario.model.Funcionario;
import com.example.funcionario.service.FuncionarioService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/funcionarios")

public class FuncionarioController {

    private final FuncionarioService Funservice;

    public FuncionarioController (FuncionarioService Funservice) {
        this.Funservice = Funservice;
    }
    @GetMapping
    public List<Funcionario> listar() {
        return Funservice.listar();
    }
    @PostMapping
    public Funcionario criar(@RequestBody @Valid Funcionario funcionario) {
        return Funservice.salvar(funcionario);
    }
    @GetMapping("/{id}")
        public Funcionario buscar(@PathVariable Long id) {
        return Funservice.buscar(id);
    }
    @PutMapping("/{id}")
    public Funcionario atualizar(@PathVariable Long id, @RequestBody Funcionario atualizado) {
        Funcionario f = Funservice.buscar(id);

        f.setNome(atualizado.getNome());
        f.setSalario(atualizado.getSalario());
        f.setCargo(atualizado.getCargo());
        f.setEmail(atualizado.getEmail());

        return Funservice.salvar(f);
    }
    @DeleteMapping("/{id}")
    public String excluir(@PathVariable Long id) {
        Funservice.excluir(id);
        return "Funcionario removido com sucesso";
    }

    @GetMapping("/buscarNome")
    public List<Funcionario> buscarPorNome(@RequestParam String nome){
        return Funservice.buscarPorNome(nome);
    }



}
