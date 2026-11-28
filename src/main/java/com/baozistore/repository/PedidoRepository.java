package com.baozistore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.baozistore.model.Pedido;

// Responsável pelo acesso aos dados dos pedidos
public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    boolean existsByClienteId(Long clienteId);

    boolean existsByProdutoId(Long produtoId);
}