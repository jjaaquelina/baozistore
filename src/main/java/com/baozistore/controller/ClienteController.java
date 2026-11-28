package com.baozistore.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.baozistore.model.Cliente;
import com.baozistore.repository.ClienteRepository;
import com.baozistore.repository.PedidoRepository;

// Aluna: Jaquelina Batista
// RU: 5577886

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteRepository repository;

    @Autowired
    private PedidoRepository pedidoRepository;

    // Cadastrar cliente
    @PostMapping
    public ResponseEntity<?> cadastrar(@RequestBody Cliente cliente) {

        if (cliente.getNome() == null || cliente.getNome().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("Informe o nome do cliente.");
        }

        cliente.setId(null);
        cliente.setClienteDesde(LocalDate.now());

        Cliente novoCliente = repository.save(cliente);

        return ResponseEntity.status(201).body(novoCliente);
    }

    // Listar todos os clientes
    @GetMapping
    public List<Cliente> listar() {
        return repository.findAll();
    }

    // Buscar cliente pelo ID
    @GetMapping("/{id}")
    public ResponseEntity<Cliente> buscar(@PathVariable("id") Long id) {

        Optional<Cliente> cliente = repository.findById(id);

        if (cliente.isPresent()) {
            return ResponseEntity.ok(cliente.get());
        }

        return ResponseEntity.notFound().build();
    }

    // Excluir cliente
    @DeleteMapping("/{id}")
    public ResponseEntity<?> excluir(@PathVariable("id") Long id) {

        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        if (pedidoRepository.existsByClienteId(id)) {
            return ResponseEntity.status(409)
                    .body("Cliente possui pedidos cadastrados.");
        }

        repository.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}