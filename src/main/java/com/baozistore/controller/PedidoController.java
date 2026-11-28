package com.baozistore.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.baozistore.model.Pedido;
import com.baozistore.model.Produto;
import com.baozistore.repository.PedidoRepository;
import com.baozistore.repository.ClienteRepository;
import com.baozistore.repository.ProdutoRepository;

// Aluna: Jaquelina Batista
// RU: 5577886

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    @Autowired
    private PedidoRepository repository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    // Cadastrar um pedido
    @PostMapping
    public ResponseEntity<?> cadastrar(@RequestBody Pedido pedido) {

        // Verificar se o cliente existe
        if (pedido.getClienteId() == null ||
                !clienteRepository.existsById(pedido.getClienteId())) {

            return ResponseEntity.badRequest()
                    .body("Cliente nao encontrado.");
        }

        // Verificar se o produto foi informado
        if (pedido.getProdutoId() == null) {
            return ResponseEntity.badRequest()
                    .body("Informe o produto.");
        }

        // Buscar o produto
        Optional<Produto> resultado = produtoRepository
                .findById(pedido.getProdutoId());

        if (!resultado.isPresent()) {
            return ResponseEntity.badRequest()
                    .body("Produto nao encontrado.");
        }

        Produto produto = resultado.get();

        // Verificar a disponibilidade do produto
        if (!Boolean.TRUE.equals(produto.getEstoque())) {
            return ResponseEntity.badRequest()
                    .body("Produto indisponivel em estoque.");
        }

        // Verificar a quantidade
        if (pedido.getQuantidade() == null ||
                pedido.getQuantidade() <= 0) {

            return ResponseEntity.badRequest()
                    .body("Quantidade invalida.");
        }

        pedido.setId(null);

        Pedido novoPedido = repository.save(pedido);

        return ResponseEntity.status(201).body(novoPedido);
    }

    // Listar todos os pedidos
    @GetMapping
    public List<Pedido> listar() {
        return repository.findAll();
    }

    // Buscar pedido pelo ID
    @GetMapping("/{id}")
    public ResponseEntity<Pedido> buscar(@PathVariable("id") Long id) {

        Optional<Pedido> pedido = repository.findById(id);

        if (pedido.isPresent()) {
            return ResponseEntity.ok(pedido.get());
        }

        return ResponseEntity.notFound().build();
    }

    // Excluir pedido
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable("id") Long id) {

        if (repository.existsById(id)) {
            repository.deleteById(id);

            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }
}