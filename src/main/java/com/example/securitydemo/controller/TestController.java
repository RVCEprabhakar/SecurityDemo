package com.example.securitydemo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
	
	@GetMapping("/public")
	public String hello() {
	    return "Public API";
	}

	    @GetMapping("/student")
	    public String test() {
	        return "Student API";
	    }

}
