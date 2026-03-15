# 🎲 Blip Bet Engine

Este projeto é um simulador de apostas (Betting Engine) desenvolvido em Java. O objetivo principal é demonstrar a aplicação de boas práticas de engenharia de software, lógica de domínio robusta e testes unitários rigorosos. Tudo desenvolvido de acordo com os requisitos do relatório final.

## O Projeto

A aplicação simula o *core* de um motor de apostas, permitindo a gestão de saldo de utilizadores, o cálculo de prémios potenciais e o ajuste dinâmico de *odds* com base no histórico de vitórias (lógica algorítmica). A interação é feita através de uma interface interativa de linha de comandos (CLI).

## Tecnologias e Ferramentas
* **Linguagem:** Java 17
* **Gestão de Dependências:** Maven
* **Testes:** JUnit 5
* **Controlo de Versões:** Git & GitHub

## Funcionalidades Principais
1. **Gestão de Utilizadores:** Criação de perfis com saldo inicial.
2. **Validação de Transações:** O motor impede rigorosamente apostas de valor negativo ou apostas que excedam o saldo disponível na conta.
3. **Cálculo de *Odds* Dinâmicas:** Um algoritmo ajusta a *odd* oferecida com base num *streak* de vitórias recentes da equipa, protegendo o limite mínimo de mercado (1.01).
4. **Interface Interativa:** Menu em ciclo contínuo para realizar múltiplas operações de teste sem reiniciar o sistema.

## Qualidade e Testes (JUnit 5)
O rigor técnico foi assegurado através de testes unitários que garantem a fiabilidade das regras de negócio. O projeto inclui cobertura para:
* Cálculos precisos de prémios financeiros.
* Lançamento de exceções (`IllegalArgumentException`, `IllegalStateException`) em casos de saldo insuficiente ou valores inválidos.
* Limites matemáticos do algoritmo de *odds*.

## Como executar localmente

1. Clona este repositório (substitui TEU_USERNAME pelo teu nome de utilizador do GitHub):
```bash
git clone [https://github.com/TEU_USERNAME/blip-beta-prep-java.git](https://github.com/TEU_USERNAME/blip-beta-prep-java.git)
```

2. Navega para a pasta do projeto e compila com o Maven:
```bash
cd blip-beta-prep-java
mvn clean install
```

3. Executa a classe `Main.java` através do teu IDE para iniciares a simulação na consola.

4. Para correr a bateria de testes:
```bash
mvn test
```