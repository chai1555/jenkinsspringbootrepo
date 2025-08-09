package com.klef;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ClientController {
	
	@GetMapping("/")
	public String home() {
		return "Jenkins Demo";
	}
	@GetMapping("/test")
	public String demo() {
		return "Deploy Spring Boot using Jenkins ";
	}

}
