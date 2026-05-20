package com.generation.helloworld.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController //Classe é do tipo controladora rest: URL,VERBO,REQUEST BODY
@RequestMapping("/hello-world") //mapea as solicitações para os Métodos da Classe
public class HelloWorldController {
	
	@GetMapping
	private String helloWordl() {
		return "Hello World!!";
	}

}
