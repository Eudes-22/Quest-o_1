// Implementa o cálculo de risco usando o algoritmo Value at Risk (VaR)
public class ValueAtRisk implements RiscoStrategy {

    @Override
    public double calcularRisco(ContextoFinanceiro contexto) {
        System.out.println("Calculando Value at Risk (VaR)...");
        // Cálculo fictício apenas para simulação
        return contexto.getValorPortfolio() * contexto.getVolatilidade() * 0.05;
    }
}

