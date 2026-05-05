package Padrao.Strategy;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PassageiroTest {

    @Test
    void deveCalcularPassagemEconomica() {
        Passageiro passageiro = new Passageiro();
        passageiro.calcularPassagemEconomica(1000.0f, 20.0f);
        // (1000 * 0.5) + (20 * 10) = 500 + 200 = 700
        assertEquals(700.0f, passageiro.getValorPassagem());
    }

    @Test
    void deveCalcularPassagemExecutiva() {
        Passageiro passageiro = new Passageiro();
        passageiro.calcularPassagemExecutiva(1000.0f, 20.0f);
        // (1000 * 1.5) + (20 * 20) + 100 = 1500 + 400 + 100 = 2000
        assertEquals(2000.0f, passageiro.getValorPassagem());
    }

    @Test
    void deveCalcularPassagemPrimeiraClasse() {
        Passageiro passageiro = new Passageiro();
        passageiro.calcularPassagemPrimeiraClasse(1000.0f, 20.0f);
        // (1000 * 3.0) + (20 * 50) + 500 = 3000 + 1000 + 500 = 4500
        assertEquals(4500.0f, passageiro.getValorPassagem());
    }
}
