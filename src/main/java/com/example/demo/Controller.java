package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
	@GetMapping("/")
	public String klu()
	{
		return "Hello Hii Deeplika";
	}
	@GetMapping("/klu")
	public String deepu()
	{
		return "Hello Hii page2";
	}

}
