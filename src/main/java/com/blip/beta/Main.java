package com.blip.beta;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BetService betService = new BetService();

        System.out.println("=====================================");
        System.out.println("   BEM-VINDO AO BLIP BET ENGINE!     ");
        System.out.println("=====================================");

        // 1. Criar o utilizador
        System.out.print("\nQual é o teu nome de utilizador? ");
        String username = scanner.nextLine();
        
        System.out.print("Qual é o teu saldo inicial (€)? ");
        double initialBalance = scanner.nextDouble();
        
        User user = new User(username, initialBalance);
        System.out.println("\n✅ Conta criada com sucesso! Saldo atual: " + user.getBalance() + "€");

        // 2. Simular a aposta
        System.out.println("\n--- NOVA APOSTA ---");
        System.out.print("Quantas vitórias seguidas tem a equipa em que vais apostar? ");
        int recentWins = scanner.nextInt();

        // Calcular a odd dinâmica usando o teu algoritmo
        double dynamicOdd = betService.calculateDynamicOdd(recentWins);
        System.out.printf("📈 A Odd dinâmica para este jogo é: %.2f\n", dynamicOdd);

        System.out.print("Quanto queres apostar (€)? ");
        double betAmount = scanner.nextDouble();

        // 3. Processar a aposta com tratamento de erros (try-catch)
        try {
            // Mostra o potencial prémio
            double potentialWin = betService.calculatePotentialWin(betAmount, dynamicOdd);
            System.out.printf("💰 Se ganhares, o teu prémio será de: %.2f€\n", potentialWin);

            // Tenta registar a aposta (vai lançar erro se não houver saldo)
            betService.placeBet(user, betAmount, dynamicOdd);
            
            System.out.println("\n✅ Aposta registada com sucesso!");
            System.out.println("Saldo restante: " + user.getBalance() + "€");
            
        } catch (IllegalArgumentException | IllegalStateException e) {
            // Apanha os erros que testaste no JUnit e mostra uma mensagem amigável
            System.out.println("\n❌ ERRO: " + e.getMessage());
        }

        System.out.println("\nObrigado por usares o Blip Bet Engine!");
        scanner.close();
    }
}