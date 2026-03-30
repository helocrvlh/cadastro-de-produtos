package com.helo.br.controllers;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.helo.br.entities.Produtos;
import com.helo.br.services.ProdutosService;

@RestController
@RequestMapping("/produtos")
public class ProdutosController {

	private final ProdutosService produtosService;

	@Autowired
	public ProdutosController(ProdutosService produtosService) {
		this.produtosService = produtosService;
	}

	@GetMapping("/home")
	public String paginaInicial() {
		return "index";
	}

	@GetMapping("/{id}")
	public ResponseEntity<Produtos> getProdutos(@PathVariable Long id) {

		Produtos produtos = produtosService.getProdutosById(id);

		if (produtos != null) {
			return ResponseEntity.ok(produtos);
		} else {
			return ResponseEntity.notFound().build();
		}

	}

	@PostMapping
	public ResponseEntity<Produtos> createProdutos(@RequestPart("produtos") Produtos produtos,
			@RequestPart("thumbnail") MultipartFile thumbnail) throws IOException {

		produtos.setThumbnail(thumbnail.getBytes());

		Produtos produtosSalvo = produtosService.saveProdutos(produtos);

		return ResponseEntity.status(HttpStatus.CREATED).body(produtosSalvo);

	}

	@GetMapping
	public List<Produtos> getAllProdutos() {
		return produtosService.getAllProdutos();
	}

	@DeleteMapping("/{id}")
	public void deleteProdutos(@PathVariable Long id) {
		produtosService.deleteProdutos(id);
	}
}
