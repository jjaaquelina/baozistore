package com.baozistore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.baozistore.model.Produto;

// Responsável pelo acesso aos dados dos produtos
public interface ProdutoRepository extends JpaRepository<Produto, Long> {

}