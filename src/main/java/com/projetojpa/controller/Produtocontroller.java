package com.projetojpa.controller;

import org.springframework.data.jpa.repository.JpaRepository;

@Restcontroller


public class Produtocontroller {
	private final ProdutoService produtoService;

	public ProdutoController(Produto Service Produto Service ) {
		this.produtoService = produtoService;
		
		
	}
	
	public Produto InserirProduto (@requestBody Produto produto) {
		return produtoService salvarProduto(produto)
	}
	public Produto BuscaProduto()
	
	
	
	
	
	
	
	


