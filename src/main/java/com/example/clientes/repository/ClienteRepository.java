package com.example.clientes.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.clientes.model.Cliente;

public interface ClienteRepository 
        extends JpaRepository<Cliente, Long> {

    // Exercício 3
    Optional<Cliente> findByEmail(String email);

    // Exercício 4
    List<Cliente> findByNome(String nome);

    // Exercício 5
    List<Cliente> findByNomeStartingWith(String nome);

}