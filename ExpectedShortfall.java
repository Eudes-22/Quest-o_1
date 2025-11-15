// Implementa o cálculo de risco usando o algoritmo Expected Shortfall (ES)
public class ExpectedShortfall implements RiscoStrategy {

    @Override
    public double calcularRisco(ContextoFinanceiro contexto) {
        System.out.println("Calculando Expected Shortfall...");
        // Cálculo fictício apenas para simulação
        return contexto.getValorPortfolio() * contexto.getVolatilidade() * 0.07;
    }
}

