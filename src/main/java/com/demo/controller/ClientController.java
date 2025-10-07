package com.demo.controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.application.repository.IClientRepository;

@RestController( )
@RequestMapping("/api/clients")
public class ClientController extends BaseController<com.demo.domain.Client, Integer> {

	public ClientController(IClientRepository clientRepository) {
		super(clientRepository);
	} 
}
