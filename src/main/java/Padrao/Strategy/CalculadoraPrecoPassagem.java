package Padrao.Strategy;

public class CalculadoraPrecoPassagem {
    private float distancia;
    private float pesoBagagem;

    public CalculadoraPrecoPassagem(float distancia, float pesoBagagem) {
        this.distancia = distancia;
        this.pesoBagagem = pesoBagagem;
    }

    public float calcular(ClasseVoo classeVoo) {
        return classeVoo.calcular(distancia, pesoBagagem);
    }
}
