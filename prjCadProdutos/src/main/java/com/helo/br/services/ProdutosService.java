package com.helo.br.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.helo.br.entities.Produtos;
import com.helo.br.repositories.ProdutosRepository;

@Service
public class ProdutosService {
	private final ProdutosRepository produtoRepository;

	@Autowired
	private ProdutosService(ProdutosRepository produtoRepository) {
		this.produtoRepository = produtoRepository;
	}

	public Produtos getProdutosById(Long id) {
		return produtoRepository.findById(id).orElse(null);
	}

	public List<Produtos> getAllProdutos() {
		return produtoRepository.findAll();
	}

	public Produtos saveProdutos(Produtos produto) {
		return produtoRepository.save(produto);
	}

	public void deleteProdutos(Long id) {
		produtoRepository.deleteById(id);
	}

}
