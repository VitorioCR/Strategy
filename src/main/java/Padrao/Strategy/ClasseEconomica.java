package Padrao.Strategy;

public class ClasseEconomica implements ClasseVoo {
    public float calcular(float distancia, float pesoBagagem) {
        return (distancia * 0.5f) + (pesoBagagem * 10.0f);
    }
}
