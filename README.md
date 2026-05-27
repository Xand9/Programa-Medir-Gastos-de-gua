# Sistema de Medicao

Projeto Java para registrar medicoes de consumo de agua, calcular o valor proporcional da academia e gerar relatorios em PDF.

## Requisitos

- Java 21
- Eclipse IDE
- Bibliotecas usadas pelo projeto:
  - OpenPDF 1.3.30
  - Bouncy Castle bcpkix-jdk15on 1.70

No ambiente original, as bibliotecas estao referenciadas em:

```text
C:/Users/Xand/Desktop/MedAcad/lib/openpdf-1.3.30.jar
C:/Users/Xand/Desktop/MedAcad/lib/bcpkix-jdk15on-1.70.jar
```

## Como abrir no Eclipse

1. Abra o Eclipse.
2. Va em `File > Import > Existing Projects into Workspace`.
3. Selecione a pasta deste projeto.
4. Confirme se as bibliotecas externas estao configuradas em `Build Path`.

## Arquivos gerados

A aplicacao gera `historico_consumo.csv` e arquivos `Relatorio_*.pdf` durante o uso. Esses arquivos nao ficam versionados no Git porque sao dados/relatorios gerados localmente.
