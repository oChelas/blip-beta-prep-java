package com.blip.beta;

public class BetService {

    // 1. Calcular o prémio potencial
    public double calculatePotentialWin(double amount, double odd) {
        validateAmount(amount);
        return amount * odd;
    }

    // 2. Registar a aposta e descontar saldo
    public void placeBet(User user, double amount, double odd) {
        validateAmount(amount);
        
        if (user.getBalance() < amount) {
            throw new IllegalStateException("Saldo insuficiente para realizar a aposta.");
        }
        
        user.deductBalance(amount);
    }

    // 3. Algoritmo de "Odd" Dinâmica (estilo HackerRank)
    // Se a equipa ganha muito, a odd desce. Odd base = 3.00.
    public double calculateDynamicOdd(int recentWins) {
        if (recentWins < 0) throw new IllegalArgumentException("Vitórias não podem ser negativas.");
        
        double baseOdd = 3.00;
        double penaltyPerWin = 0.40;
        double finalOdd = baseOdd - (recentWins * penaltyPerWin);
        
        // A odd nunca pode ser inferior a 1.01 (limite do mercado)
        return Math.max(1.01, finalOdd);
    }

    private void validateAmount(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("O valor da aposta tem de ser estritamente positivo.");
        }
    }
}