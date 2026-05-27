package medicao;

public class Medicao {

	private String dataGeracao;

    private double leituraAnterior;
    private double leituraAtual;

    private double consumoTotalPredio;

    private double valorAguaPredio;
    private double valorEsgotoPredio;
    private double taxaLixo;

    // ========================
    // GETS E SETS
    // ========================

    public String getDataGeracao() {
        return dataGeracao;
    }

    public void setDataGeracao(String dataGeracao) {
        this.dataGeracao = dataGeracao;
    }

    public double getLeituraAnterior() {
        return leituraAnterior;
    }

    public void setLeituraAnterior(double leituraAnterior) {
        this.leituraAnterior = leituraAnterior;
    }

    public double getLeituraAtual() {
        return leituraAtual;
    }

    public void setLeituraAtual(double leituraAtual) {
        this.leituraAtual = leituraAtual;
    }

    public double getConsumoTotalPredio() {
        return consumoTotalPredio;
    }

    public void setConsumoTotalPredio(double consumoTotalPredio) {
        this.consumoTotalPredio = consumoTotalPredio;
    }

    public double getValorAguaPredio() {
        return valorAguaPredio;
    }

    public void setValorAguaPredio(double valorAguaPredio) {
        this.valorAguaPredio = valorAguaPredio;
    }

    public double getValorEsgotoPredio() {
        return valorEsgotoPredio;
    }

    public void setValorEsgotoPredio(double valorEsgotoPredio) {
        this.valorEsgotoPredio = valorEsgotoPredio;
    }

    public double getTaxaLixo() {
        return taxaLixo;
    }

    public void setTaxaLixo(double taxaLixo) {
        this.taxaLixo = taxaLixo;
    }

    // ========================
    // REGRAS DE NEGÓCIO
    // ========================

    public double getConsumoAcademia() {
        double consumo = leituraAtual - leituraAnterior;

        if (consumo < 0) {
            throw new IllegalArgumentException("Leitura atual não pode ser menor que a anterior.");
        }

        return consumo;
    }

    public double getPercentualAcademia() {
        if (consumoTotalPredio == 0) {
            throw new IllegalArgumentException("Consumo total do prédio não pode ser zero.");
        }

        return getConsumoAcademia() / consumoTotalPredio;
    }

    public double getValorTotalAguaEsgotoPredio() {
        return valorAguaPredio + valorEsgotoPredio;
    }

    public double getValorProporcionalAcademia() {
        return getValorTotalAguaEsgotoPredio() * getPercentualAcademia();
    }

    public double getValorTotalPagar() {
        return getValorProporcionalAcademia() + taxaLixo;
    }
}