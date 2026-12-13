package com.meuexemplo.meuteste;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

class RaizesControllerTests {

	private final RaizesController controller = new RaizesController();

	@Test
	void calculaDuasRaizes() {
		var resposta = controller.calcular(new BigDecimal("1"), new BigDecimal("-3"), new BigDecimal("2"));
		assertEquals(List.of("2", "1"), resposta.getBody().raizes());
	}

	@Test
	void calculaRaizUnica() {
		var resposta = controller.calcular(new BigDecimal("1"), new BigDecimal("-2"), new BigDecimal("1"));
		assertEquals(List.of("1"), resposta.getBody().raizes());
	}

	@Test
	void informaAusenciaDeRaizesReais() {
		var resposta = controller.calcular(new BigDecimal("1"), BigDecimal.ZERO, BigDecimal.ONE);
		assertEquals(List.of(), resposta.getBody().raizes());
		assertEquals("A equação não possui raiz real.", resposta.getBody().mensagem());
	}

	@Test
	void rejeitaCoeficienteAZero() {
		var resposta = controller.calcular(BigDecimal.ZERO, BigDecimal.ONE, BigDecimal.ONE);
		assertEquals(HttpStatus.BAD_REQUEST, resposta.getStatusCode());
	}

	@Test
	void calculaCoeficientesDecimais() {
		var resposta = controller.calcular(new BigDecimal("0.5"), new BigDecimal("-1.5"), BigDecimal.ONE);
		assertEquals(List.of("2", "1"), resposta.getBody().raizes());
	}

	@Test
	void preservaRaizPequenaQuandoCoeficientesSaoMuitoDiferentes() {
		var resposta = controller.calcular(BigDecimal.ONE, new BigDecimal("-1E+40"), BigDecimal.ONE);
		assertEquals(List.of("1E+40", "1E-40"), resposta.getBody().raizes());
	}
}
