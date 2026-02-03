package com.projetojpa.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projetojpa.entity.Cliente;
import com.projetojpa.service.ClienteService;

@RestController
@RequestMapping("/cliente")

public class ClienteController {

	private final ClienteService clienteService;
	
	@Autowired
	public ClienteController(ClienteService clienteService) {
		this.clienteService = clienteService;
	}
	
	@PostMapping
	public Cliente insertClient (@RequestBody Cliente cliente) {
		return clienteService.saveClient(cliente);
	}
	
	@GetMapping("/{id}")
	public Cliente searchClientById (@PathVariable Long id) {
		return clienteService.findClientById(id);
	}
	
	@GetMapping
	public List<Cliente> searchAllClient (){
		return clienteService.getAllClients();
	}
	
	@DeleteMapping("/{id}")
	public void deleteClient (@PathVariable Long id) {
		clienteService.deleteClient(id);
	}
	
}
	
	
	
	
	
	
	


