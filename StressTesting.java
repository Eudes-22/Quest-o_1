// Implementa o cálculo de risco usando o algoritmo Stress Testing
public class StressTesting implements RiscoStrategy {

    @Override
    public double calcularRisco(ContextoFinanceiro contexto) {
        System.out.println("Executando Stress Testing...");
        // Cálculo fictício apenas para simulação
        return contexto.getValorPortfolio() * (contexto.getVolatilidade() + contexto.getTaxaJuros()) * 0.1;
    }
}


