package com.projetojpa.entity;

import jakarta.persistence.Column;

import:jakarta.persistence:GenerateValue;
import:jakarta.persistence:GenerationType;
import:jakarta.persistence:Entity;
import:jakarta.persistence:id;

@Entity


public class Entity {
	
	private long id;
	
	@Column(name = "nome")
	private String none;
	
	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getNone() {
		return none;
	}

	public void setNone(String none) {
		this.none = none;
	}

	public double getPreco() {
		return preco;
	}

	public void setPreco(double preco) {
		this.preco = preco;
	}

	@Column(name = "preco")
	private double preco;
	

}
