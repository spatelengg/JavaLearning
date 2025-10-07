package com.demo.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


import com.demo.application.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;


@RestController()
@RequestMapping("/api/login")
public class LoginController {

	@Autowired
	private AuthenticationManager authManager;

	@Autowired
	private JwtUtil jwtUtil;

	@PostMapping("")
	public String doLogin(@RequestParam String username, @RequestParam String password) {	 
			authManager.authenticate(new UsernamePasswordAuthenticationToken(username, password));
			return jwtUtil.generateToken(username); 
	}
}
