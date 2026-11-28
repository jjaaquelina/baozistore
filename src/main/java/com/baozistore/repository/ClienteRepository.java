package com.baozistore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.baozistore.model.Cliente;

// Responsável pelo acesso aos dados dos clientes
public interface ClienteRepository extends JpaRepository<Cliente, Long> {

}