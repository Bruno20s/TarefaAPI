package com.tarefa3.demo.Controller;

import com.tarefa3.demo.model.Cliente;
import com.tarefa3.demo.Repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteRepository repository;

    // Exercício 7 - POST
    @PostMapping
    public Cliente cadastrar(@RequestBody Cliente cliente) {
        return repository.save(cliente);
    }

    // Exercício 8 - GET todos
    @GetMapping
    public List<Cliente> listar() {
        return repository.findAll();
    }

    // Exercício 9 - GET por ID
    @GetMapping("/{id}")
    public Cliente buscarPorId(@PathVariable Long id) {
        Optional<Cliente> cliente = repository.findById(id);
        return cliente.orElse(null);
    }

    // Exercício 10 - DELETE
    @DeleteMapping("/{id}")
    public String deletar(@PathVariable Long id) {
        repository.deleteById(id);
        return "Cliente removido com sucesso!";
    }

    // Exercício 11 - Buscar por nome
    @GetMapping("/buscarPorNome")
    public List<Cliente> buscarPorNome(@RequestParam String nome) {
        return repository.findByNome(nome);
    }

    // Exercício 11 - Buscar por email
    @GetMapping("/buscarPorEmail")
    public Optional<Cliente> buscarPorEmail(@RequestParam String email) {
        return repository.findByEmail(email);
    }
}