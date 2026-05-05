package Padrao.Strategy;

public class PrimeiraClasse implements ClasseVoo {
    public float calcular(float distancia, float pesoBagagem) {
        return (distancia * 3.0f) + (pesoBagagem * 50.0f) + 500.0f;
    }
}
