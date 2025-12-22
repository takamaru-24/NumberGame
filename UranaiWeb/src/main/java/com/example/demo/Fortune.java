package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class Fortune {
	@GetMapping("/")
	public String fortune() {
		return "index";
	
	}

	@PostMapping("/fortune")
	public String fortuneStart() {
		double fn = Math.random(); //0.0~1.0の乱数
		if (fn >= 0.7) {
			return "greetFortune";
		} else if (fn >= 0.4) {
			return "middleFortune";

		} else if (fn >= 0.1) {
			return "smallFortune";
		} else {
			return "misFortune";
		}
	}
}