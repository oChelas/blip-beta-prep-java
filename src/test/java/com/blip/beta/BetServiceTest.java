package com.blip.beta;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BetServiceTest {

    private BetService betService;

    @BeforeEach
    void setUp() {
        // Inicializado antes de cada teste para garantir isolamento
        betService = new BetService(); 
    }

    @Test
    void shouldCalculateCorrectPotentialWin() {
        double expectedWin = 15.0; // 10€ * 1.50
        double actualWin = betService.calculatePotentialWin(10.0, 1.50);
        
        assertEquals(expectedWin, actualWin, 0.001, "O cálculo do prémio está incorreto.");
    }

    @Test
    void shouldThrowExceptionWhenBetAmountIsNegative() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class, 
            () -> betService.calculatePotentialWin(-5.0, 2.0)
        );
        
        assertEquals("O valor da aposta tem de ser estritamente positivo.", exception.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenBalanceIsInsufficient() {
        User user = new User("joao_aposta", 5.0); // Saldo de 5€
        
        IllegalStateException exception = assertThrows(
            IllegalStateException.class,
            () -> betService.placeBet(user, 10.0, 2.0) // Tenta apostar 10€
        );
        
        assertEquals("Saldo insuficiente para realizar a aposta.", exception.getMessage());
    }

    @Test
    void shouldDeductBalanceWhenBetIsSuccessful() {
        User user = new User("maria_win", 50.0);
        betService.placeBet(user, 10.0, 1.50);
        
        assertEquals(40.0, user.getBalance(), 0.001, "O saldo não foi descontado corretamente.");
    }

    @Test
    void shouldCalculateDynamicOddCorrectlyBasedOnWins() {
        // 3 vitórias = 3.00 - (3 * 0.40) = 1.80
        double expectedOdd = 1.80;
        double actualOdd = betService.calculateDynamicOdd(3);
        
        assertEquals(expectedOdd, actualOdd, 0.001);
    }
    
    @Test
    void shouldNotDropOddBelowMinimumThreshold() {
        // 10 vitórias fariam a odd ficar negativa, o algoritmo tem de segurar em 1.01
        double expectedOdd = 1.01;
        double actualOdd = betService.calculateDynamicOdd(10);
        
        assertEquals(expectedOdd, actualOdd, 0.001);
    }
}