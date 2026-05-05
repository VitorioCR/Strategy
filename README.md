# Strategy - Tema Aeroporto

Este projeto implementa o padrão de projeto **Strategy** em Java, adaptado para um sistema de aeroporto onde o preço da passagem varia de acordo com a classe de voo escolhida.

## Estrutura

- `ClasseVoo` (Interface/Strategy): Define o método `calcular(distancia, pesoBagagem)`.
- `ClasseEconomica`, `ClasseExecutiva`, `PrimeiraClasse` (Concrete Strategies): Implementam as regras de cálculo de preço para cada classe de voo.
- `CalculadoraPrecoPassagem` (Context): Mantém os dados da passagem (distância e peso da bagagem) e utiliza a estratégia fornecida para calcular o preço.
- `Passageiro` (Client): Define o tipo de classe desejada para o cálculo da passagem através dos métodos `calcularPassagemEconomica`, `calcularPassagemExecutiva` e `calcularPassagemPrimeiraClasse`.

## Diagrama de Classes

![Diagrama de Classes](diagrama.png)

## Como testar

Para rodar os testes unitários criados no JUnit 5, você pode executar o comando abaixo usando o Maven na raiz do projeto (ou usar a sua IDE como IntelliJ / Eclipse):

```bash
mvn test
```
