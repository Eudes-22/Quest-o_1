// Classe cliente que demonstra o uso do padrão Strategy
public class Main {
    public static void main(String[] args) {
        // Cria um contexto financeiro com dados simulados
        ContextoFinanceiro contexto = new ContextoFinanceiro(1_000_000, 0.2, 0.05);

        // Define a estratégia inicial como ValueAtRisk
        CalculadoraDeRisco calculadora = new CalculadoraDeRisco(new ValueAtRisk());
        System.out.println("Resultado: " + calculadora.calcular(contexto));

        // Troca para ExpectedShortfall em tempo de execução
        calculadora.setEstrategia(new ExpectedShortfall());
        System.out.println("Resultado: " + calculadora.calcular(contexto));

        // Troca para StressTesting em tempo de execução
        calculadora.setEstrategia(new StressTesting());
        System.out.println("Resultado: " + calculadora.calcular(contexto));
    }
}
