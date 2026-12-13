package com.meuexemplo.meuteste;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
class CalculadoraPaginaController {

	@GetMapping("/calculadora")
	String calculadora() {
		return "forward:/index.html";
	}
}
