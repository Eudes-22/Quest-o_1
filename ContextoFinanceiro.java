// Contém os parâmetros financeiros compartilhados entre os algoritmos
public class ContextoFinanceiro {
    private double valorPortfolio;
    private double volatilidade;
    private double taxaJuros;

    public ContextoFinanceiro(double valorPortfolio, double volatilidade, double taxaJuros) {
        this.valorPortfolio = valorPortfolio;
        this.volatilidade = volatilidade;
        this.taxaJuros = taxaJuros;
    }

    public double getValorPortfolio() { return valorPortfolio; }
    public double getVolatilidade() { return volatilidade; }
    public double getTaxaJuros() { return taxaJuros; }
}
  

