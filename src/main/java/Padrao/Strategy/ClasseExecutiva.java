package Padrao.Strategy;

public class ClasseExecutiva implements ClasseVoo {
    public float calcular(float distancia, float pesoBagagem) {
        return (distancia * 1.5f) + (pesoBagagem * 20.0f) + 100.0f;
    }
}
