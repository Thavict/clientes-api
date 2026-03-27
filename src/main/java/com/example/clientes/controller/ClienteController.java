package com.example.clientes.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.clientes.model.Cliente;
import com.example.clientes.repository.ClienteRepository;

import jakarta.validation.Valid;

@RestController
@RequestMapping("clientes")
public class ClienteController {

     @Autowired
    private ClienteRepository repository;

    // Exercício 7 — POST
    @PostMapping
    public Cliente salvar(@Valid @RequestBody Cliente cliente) {
        return repository.save(cliente);
    }

    // Exercício 8 — GET todos
    @GetMapping
    public List<Cliente> listarTodos() {
        return repository.findAll();
    }

    // Exercício 9 — GET por ID
    @GetMapping("/{id}")
    public Optional<Cliente> buscarPorId(@PathVariable Long id) {
        return repository.findById(id);
    }

    // Exercício 10 — DELETE
    @DeleteMapping("/{id}")
    public String remover(@PathVariable Long id) {
        repository.deleteById(id);
        return "Cliente removido com sucesso!";
    }

    // Exercício 11 — Buscar por nome
    @GetMapping("/buscarPorNome")
    public List<Cliente> buscarPorNome(
            @RequestParam String nome) {

        return repository.findByNomeStartingWith(nome);
    }

    // Exercício 11 — Buscar por email
    @GetMapping("/buscarPorEmail")
    public Optional<Cliente> buscarPorEmail(
            @RequestParam String email) {

        return repository.findByEmail(email);
    }

}
