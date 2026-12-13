package com.meuexemplo.meuteste;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.web.server.LocalServerPort;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
class CalculadoraPaginaTests {

	@LocalServerPort
	private int port;

	@Test
	void disponibilizaPaginaInterativaEmCalculadora() throws Exception {
		try (HttpClient cliente = HttpClient.newHttpClient()) {
			HttpRequest requisicao = HttpRequest.newBuilder(URI.create("http://localhost:" + port + "/calculadora"))
					.GET().build();
			HttpResponse<String> resposta = cliente.send(requisicao, HttpResponse.BodyHandlers.ofString());

			assertEquals(200, resposta.statusCode());
			assertTrue(resposta.headers().firstValue("Content-Type").orElse("").startsWith("text/html"));
			assertTrue(resposta.body().contains("<form id=\"calculadora\">"));
			assertTrue(resposta.body().contains("fetch(\"/api/raizes?\""));
		}
	}
}
