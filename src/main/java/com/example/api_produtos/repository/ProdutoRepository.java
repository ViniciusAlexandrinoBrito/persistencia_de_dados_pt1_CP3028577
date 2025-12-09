package com.example.api_produtos.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.api_produtos.models.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    List<Produto> findByNome(String Nome);
    List<Produto> findByNomeContaining(String parteNome);

}