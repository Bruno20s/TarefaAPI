package com.tarefa3.demo.Repository;

import com.tarefa3.demo.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    // Exercício 3
    Optional<Cliente> findByEmail(String email);

    // Exercício 4
    List<Cliente> findByNome(String nome);

    // Exercício 5
    List<Cliente> findByNomeStartingWith(String nome);
}