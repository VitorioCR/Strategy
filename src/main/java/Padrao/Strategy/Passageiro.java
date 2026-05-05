package Padrao.Strategy;

public class Passageiro {
    private float valorPassagem;

    public float getValorPassagem() {
        return valorPassagem;
    }

    public void calcularPassagemEconomica(float distancia, float pesoBagagem) {
        CalculadoraPrecoPassagem calc = new CalculadoraPrecoPassagem(distancia, pesoBagagem);
        this.valorPassagem = calc.calcular(new ClasseEconomica());
    }

    public void calcularPassagemExecutiva(float distancia, float pesoBagagem) {
        CalculadoraPrecoPassagem calc = new CalculadoraPrecoPassagem(distancia, pesoBagagem);
        this.valorPassagem = calc.calcular(new ClasseExecutiva());
    }

    public void calcularPassagemPrimeiraClasse(float distancia, float pesoBagagem) {
        CalculadoraPrecoPassagem calc = new CalculadoraPrecoPassagem(distancia, pesoBagagem);
        this.valorPassagem = calc.calcular(new PrimeiraClasse());
    }
}
