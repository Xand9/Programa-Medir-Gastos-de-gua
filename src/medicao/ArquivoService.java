package medicao;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ArquivoService {

    private final String CAMINHO_ARQUIVO = "historico_consumo.csv";

    // =========================
    // SALVAR MEDIÇÃO COMPLETA
    // =========================
    public void salvar(Medicao medicao) throws IOException {

        boolean arquivoExiste = new File(CAMINHO_ARQUIVO).exists();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(CAMINHO_ARQUIVO, true))) {

            // Cabeçalho (somente se arquivo novo)
            if (!arquivoExiste) {
                writer.write("DATA;LEITURA_ANTERIOR;LEITURA_ATUAL;CONSUMO;PERCENTUAL;VALOR_AGUA;VALOR_ESGOTO;TAXA_LIXO;TOTAL\n");
            }

            String linha = medicao.getDataGeracao() + ";" +
                    medicao.getLeituraAnterior() + ";" +
                    medicao.getLeituraAtual() + ";" +
                    medicao.getConsumoAcademia() + ";" +
                    medicao.getPercentualAcademia() + ";" +
                    medicao.getValorAguaPredio() + ";" +
                    medicao.getValorEsgotoPredio() + ";" +
                    medicao.getTaxaLixo() + ";" +
                    medicao.getValorTotalPagar() + "\n";

            writer.write(linha);
        }
    }

    // =========================
    // BUSCAR ÚLTIMA LEITURA
    // =========================
    public double buscarUltimaLeitura() {

        File arquivo = new File(CAMINHO_ARQUIVO);

        if (!arquivo.exists()) {
            return 0.0;
        }

        List<String> linhas = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(arquivo))) {

            String linha;

            while ((linha = reader.readLine()) != null) {
                linhas.add(linha);
            }

        } catch (IOException e) {
            e.printStackTrace();
            return 0.0;
        }

        // Se só tem cabeçalho ou vazio
        if (linhas.size() <= 1) {
            return 0.0;
        }

        // Última linha válida
        String ultimaLinha = linhas.get(linhas.size() - 1);

        String[] partes = ultimaLinha.split(";");

        // Índice 2 = LEITURA_ATUAL
        return Double.parseDouble(partes[2]);
    }
}