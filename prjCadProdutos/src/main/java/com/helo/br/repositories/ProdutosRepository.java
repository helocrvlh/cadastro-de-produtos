package com.helo.br.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.helo.br.entities.Produtos;

public interface ProdutosRepository extends JpaRepository<Produtos, Long> {

}
