// Classe que atua como contexto do padrão Strategy
// Permite trocar de algoritmo em tempo de execução
public class CalculadoraDeRisco {
    private RiscoStrategy estrategiaAtual;

    // Injeção de dependência: a estratégia é passada externamente
    public CalculadoraDeRisco(RiscoStrategy estrategiaInicial) {
        this.estrategiaAtual = estrategiaInicial;
    }

    // Permite alterar a estratégia em tempo de execução
    public void setEstrategia(RiscoStrategy novaEstrategia) {
        this.estrategiaAtual = novaEstrategia;
    }

    // Executa o cálculo delegando à estratégia atual
    public double calcular(ContextoFinanceiro contexto) {
        return estrategiaAtual.calcularRisco(contexto);
    }
}

