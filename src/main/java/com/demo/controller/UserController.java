package com.demo.controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
 
import com.demo.application.repository.*;

@RestController( )
@RequestMapping("/api/users")
public class UserController extends BaseController<com.demo.domain.User, Integer> {

	public UserController(IUserRepository userRepository) {
		super(userRepository);
	} 
}
