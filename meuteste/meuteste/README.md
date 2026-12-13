# Calculadora de equações quadráticas

Aplicação web que calcula as raízes reais de equações na forma **ax² + bx + c = 0**. Ela informa quando há duas raízes, uma raiz ou nenhuma raiz real.

## Pré-requisitos

- JDK 25 instalado e configurado em `JAVA_HOME`.
- Acesso à internet na primeira execução, para baixar o Maven e as dependências.

Não é necessário instalar o Maven separadamente: o projeto inclui o Maven Wrapper.

## Executar a aplicação

No Windows, abra um terminal na pasta que contém o arquivo `pom.xml` e execute:

```powershell
.\mvnw.cmd spring-boot:run
```

Após a inicialização, acesse [http://localhost:8080/calculadora](http://localhost:8080/calculadora). Para encerrar a aplicação, pressione `Ctrl+C` no terminal.

## Usar a calculadora

1. Informe os coeficientes **a**, **b** e **c**. O valor de **a** deve ser diferente de zero.
2. Clique em **Calcular** para visualizar o resultado.
3. Use **Limpar** para apagar os valores dos campos.

Por exemplo, para `a = 1`, `b = -3` e `c = 2`, as raízes são `2` e `1`.

## API

A aplicação também disponibiliza `GET /api/raizes`, com os parâmetros obrigatórios `a`, `b` e `c`. Exemplo:

```text
http://localhost:8080/api/raizes?a=1&b=-3&c=2
```

Resposta:

```json
{
  "mensagem": "A equação possui duas raízes reais.",
  "raizes": ["2", "1"]
}
```

Se `a` for zero, a API retorna HTTP 400. Quando não há raízes reais, retorna uma mensagem e uma lista vazia de raízes.

## Executar os testes

Na pasta do projeto, execute:

```powershell
.\mvnw.cmd test
```
