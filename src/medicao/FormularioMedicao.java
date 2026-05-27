package medicao;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class FormularioMedicao extends JFrame {

    private JTextField txtLeituraAnterior;
    private JTextField txtLeituraAtual;
    private JTextField txtConsumoPredio;
    private JTextField txtValorAgua;
    private JTextField txtValorEsgoto;
    private JTextField txtTaxaLixo;

    private JButton btnProcessar;

    private ArquivoService arquivoService;

    public FormularioMedicao() {

        arquivoService = new ArquivoService();

        setTitle("Sistema de Medição de Água - Academia");
        setSize(500, 400);
        setLayout(new GridLayout(7, 2, 10, 10));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // =========================
        // CAMPOS
        // =========================

        add(new JLabel("Leitura Anterior:"));
        txtLeituraAnterior = new JTextField();
        add(txtLeituraAnterior);

        add(new JLabel("Leitura Atual:"));
        txtLeituraAtual = new JTextField();
        add(txtLeituraAtual);

        add(new JLabel("Consumo Total do Prédio (m³):"));
        txtConsumoPredio = new JTextField();
        add(txtConsumoPredio);

        add(new JLabel("Valor Água (R$):"));
        txtValorAgua = new JTextField();
        add(txtValorAgua);

        add(new JLabel("Valor Esgoto (R$):"));
        txtValorEsgoto = new JTextField();
        add(txtValorEsgoto);

        add(new JLabel("Taxa de Lixo (R$):"));
        txtTaxaLixo = new JTextField();
        add(txtTaxaLixo);

        // =========================
        // BOTÃO
        // =========================

        btnProcessar = new JButton("Gerar Relatório");
        btnProcessar.addActionListener(e -> acaoBotao());
        add(new JLabel());
        add(btnProcessar);

        setVisible(true);
    }

    private void acaoBotao() {

        try {
            Medicao medicao = new Medicao();

            // =========================
            // DATA AUTOMÁTICA
            // =========================
            String dataAtual = LocalDate.now()
                    .format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));

            medicao.setDataGeracao(dataAtual);

            // =========================
            // CAPTURA DOS DADOS
            // =========================

            double leituraAnterior = Double.parseDouble(txtLeituraAnterior.getText());
            double leituraAtual = Double.parseDouble(txtLeituraAtual.getText());

            medicao.setLeituraAnterior(leituraAnterior);
            medicao.setLeituraAtual(leituraAtual);

            medicao.setConsumoTotalPredio(Double.parseDouble(txtConsumoPredio.getText()));
            medicao.setValorAguaPredio(Double.parseDouble(txtValorAgua.getText()));
            medicao.setValorEsgotoPredio(Double.parseDouble(txtValorEsgoto.getText()));
            medicao.setTaxaLixo(Double.parseDouble(txtTaxaLixo.getText()));

            // =========================
            // PROCESSAMENTO
            // =========================

            arquivoService.salvar(medicao);

            RelatorioService relatorio = new RelatorioService();
            relatorio.gerarPDF(medicao);

            JOptionPane.showMessageDialog(this,
                    "Relatório gerado com sucesso!\nValor total: R$ "
                            + String.format("%.2f", medicao.getValorTotalPagar()));

            limparCampos();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Digite apenas números válidos!");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao salvar arquivo!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro inesperado: " + ex.getMessage());
        }
    }

    private void limparCampos() {
        txtLeituraAnterior.setText("");
        txtLeituraAtual.setText("");
        txtConsumoPredio.setText("");
        txtValorAgua.setText("");
        txtValorEsgoto.setText("");
        txtTaxaLixo.setText("");
    }
}