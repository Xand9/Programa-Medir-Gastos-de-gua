package medicao;

import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfWriter;

import java.io.FileOutputStream;

public class RelatorioService {

    public void gerarPDF(Medicao medicao) {

        Document documento = new Document();

        try {
            String data = medicao.getDataGeracao();
            String nomeArquivo = "Relatorio_" + data.replace("/", "-") + ".pdf";

            PdfWriter.getInstance(documento, new FileOutputStream(nomeArquivo));

            documento.open();

            // =========================
            // FONTES
            // =========================
            Font titulo = new Font(Font.HELVETICA, 16, Font.BOLD);
            Font normal = new Font(Font.HELVETICA, 12);
            Font destaque = new Font(Font.HELVETICA, 12, Font.BOLD);

            // =========================
            // TÍTULO
            // =========================
            Paragraph pTitulo = new Paragraph("RELATÓRIO DE CONSUMO DE ÁGUA", titulo);
            pTitulo.setAlignment(Element.ALIGN_CENTER);
            documento.add(pTitulo);

            documento.add(new Paragraph(" "));
            documento.add(new Paragraph("Data de Geração: " + data, normal));
            documento.add(new Paragraph(" "));

            // =========================
            // DADOS DE CONSUMO
            // =========================
            documento.add(new Paragraph("DADOS DE CONSUMO", destaque));
            documento.add(new Paragraph("----------------------------------------"));

            documento.add(new Paragraph("Leitura Anterior: " + medicao.getLeituraAnterior() + " m³", normal));
            documento.add(new Paragraph("Leitura Atual: " + medicao.getLeituraAtual() + " m³", normal));
            documento.add(new Paragraph("Consumo da Academia: " + String.format("%.2f", medicao.getConsumoAcademia()) + " m³", normal));
            documento.add(new Paragraph("Consumo Total do Prédio: " + medicao.getConsumoTotalPredio() + " m³", normal));

            documento.add(new Paragraph("Percentual da Academia: "
                    + String.format("%.2f", medicao.getPercentualAcademia() * 100) + " %", normal));

            documento.add(new Paragraph(" "));

            // =========================
            // VALORES
            // =========================
            documento.add(new Paragraph("VALORES", destaque));
            documento.add(new Paragraph("----------------------------------------"));

            documento.add(new Paragraph("Valor Água (Prédio): R$ "
                    + String.format("%.2f", medicao.getValorAguaPredio()), normal));

            documento.add(new Paragraph("Valor Esgoto (Prédio): R$ "
                    + String.format("%.2f", medicao.getValorEsgotoPredio()), normal));

            documento.add(new Paragraph("Água + Esgoto (Total): R$ "
                    + String.format("%.2f", medicao.getValorTotalAguaEsgotoPredio()), normal));

            documento.add(new Paragraph("Valor Proporcional (Academia): R$ "
                    + String.format("%.2f", medicao.getValorProporcionalAcademia()), normal));

            documento.add(new Paragraph("Taxa de Lixo: R$ "
                    + String.format("%.2f", medicao.getTaxaLixo()), normal));

            documento.add(new Paragraph(" "));

            // =========================
            // CÁLCULOS DETALHADOS
            // =========================
            documento.add(new Paragraph("CÁLCULO DETALHADO", destaque));
            documento.add(new Paragraph("----------------------------------------"));

            documento.add(new Paragraph(
                    "Consumo = Leitura Atual - Leitura Anterior = "
                            + medicao.getLeituraAtual() + " - "
                            + medicao.getLeituraAnterior() + " = "
                            + String.format("%.2f", medicao.getConsumoAcademia()) + " m³"
            ));

            documento.add(new Paragraph(
                    "% Academia = Consumo / Consumo Prédio = "
                            + String.format("%.2f", medicao.getConsumoAcademia()) + " / "
                            + medicao.getConsumoTotalPredio() + " = "
                            + String.format("%.2f", medicao.getPercentualAcademia() * 100) + " %"
            ));

            documento.add(new Paragraph(
                    "Valor Proporcional = (Água + Esgoto) * % = "
                            + String.format("%.2f", medicao.getValorTotalAguaEsgotoPredio())
                            + " * "
                            + String.format("%.2f", medicao.getPercentualAcademia() * 100)
                            + "% = R$ "
                            + String.format("%.2f", medicao.getValorProporcionalAcademia())
            ));

            documento.add(new Paragraph(
                    "Total = Valor Proporcional + Taxa Lixo = "
                            + String.format("%.2f", medicao.getValorProporcionalAcademia())
                            + " + "
                            + String.format("%.2f", medicao.getTaxaLixo())
                            + " = R$ "
                            + String.format("%.2f", medicao.getValorTotalPagar())
            ));

            documento.add(new Paragraph(" "));

            // =========================
            // TOTAL FINAL
            // =========================
            documento.add(new Paragraph("----------------------------------------"));
            documento.add(new Paragraph("TOTAL A PAGAR: R$ "
                    + String.format("%.2f", medicao.getValorTotalPagar()), destaque));

            documento.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}