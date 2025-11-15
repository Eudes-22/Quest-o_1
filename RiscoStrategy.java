// Define o contrato que todos os algoritmos de risco devem seguir
public interface RiscoStrategy {
    double calcularRisco(ContextoFinanceiro contexto);
}
