package com.baozistore.controller;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.baozistore.model.Produto;
import com.baozistore.repository.ProdutoRepository;
import com.baozistore.repository.PedidoRepository;

// Aluna: Jaquelina Batista
// RU: 5577886

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoRepository repository;

    @Autowired
    private PedidoRepository pedidoRepository;

    // Cadastrar produto
    @PostMapping
    public ResponseEntity<?> cadastrar(@RequestBody Produto produto) {

        if (produto.getNome() == null || produto.getNome().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("Informe o nome do produto.");
        }

        if (produto.getPreco() == null || produto.getPreco().compareTo(BigDecimal.ZERO) <= 0) {
            return ResponseEntity.badRequest().body("Informe um preco maior que zero.");
        }

        produto.setId(null);

        Produto novoProduto = repository.save(produto);

        return ResponseEntity.status(201).body(novoProduto);
    }

    // Listar todos os produtos
    @GetMapping
    public List<Produto> listar() {
        return repository.findAll();
    }

    // Buscar produto pelo ID
    @GetMapping("/{id}")
    public ResponseEntity<Produto> buscar(@PathVariable("id") Long id) {

        Optional<Produto> produto = repository.findById(id);

        if (produto.isPresent()) {
            return ResponseEntity.ok(produto.get());
        }

        return ResponseEntity.notFound().build();
    }

    // Excluir produto
    @DeleteMapping("/{id}")
    public ResponseEntity<?> excluir(@PathVariable("id") Long id) {

        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        if (pedidoRepository.existsByProdutoId(id)) {
            return ResponseEntity.status(409)
                    .body("Produto possui pedidos cadastrados.");
        }

        repository.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}