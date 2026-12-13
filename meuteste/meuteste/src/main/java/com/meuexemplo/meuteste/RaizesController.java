package com.meuexemplo.meuteste;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RaizesController {

	private static final MathContext PRECISAO = MathContext.DECIMAL128;
	private static final BigDecimal QUATRO = BigDecimal.valueOf(4);
	private static final BigDecimal DOIS = BigDecimal.valueOf(2);

	@GetMapping("/api/raizes")
	public ResponseEntity<Resultado> calcular(@RequestParam BigDecimal a, @RequestParam BigDecimal b,
			@RequestParam BigDecimal c) {
		if (a.signum() == 0) {
			return ResponseEntity.badRequest().body(new Resultado("O valor de a deve ser diferente de zero.", List.of()));
		}

		BigDecimal delta = b.multiply(b).subtract(QUATRO.multiply(a).multiply(c));
		if (delta.signum() < 0) {
			return ResponseEntity.ok(new Resultado("A equação não possui raiz real.", List.of()));
		}

		BigDecimal denominador = DOIS.multiply(a);
		BigDecimal menosB = b.negate();
		if (delta.signum() == 0) {
			return ResponseEntity.ok(new Resultado("A equação possui uma raiz real.",
					List.of(formatar(menosB.divide(denominador, PRECISAO)))));
		}

		BigDecimal raizDelta = delta.sqrt(PRECISAO);
		// Calcula primeiro a raiz sem subtração entre valores quase iguais.
		BigDecimal q = b.add(b.signum() >= 0 ? raizDelta : raizDelta.negate())
				.negate().divide(DOIS);
		String raizMaiorPrecisao = formatar(q.divide(a, PRECISAO));
		String outraRaiz = formatar(c.divide(q, PRECISAO));
		return ResponseEntity.ok(new Resultado("A equação possui duas raízes reais.",
				b.signum() < 0 ? List.of(raizMaiorPrecisao, outraRaiz)
						: List.of(outraRaiz, raizMaiorPrecisao)));
	}

	private String formatar(BigDecimal valor) {
		return valor.stripTrailingZeros().toString();
	}

	public record Resultado(String mensagem, List<String> raizes) {
	}
}
