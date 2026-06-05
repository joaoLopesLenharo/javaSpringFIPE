package br.curso.alura.tabelaFIPE.model;

public record Veiculo(
        Integer TipoVeiculo,
        String Valor,
        String Marca,
        String Modelo,
        Integer AnoModelo,
        String Combustivel,
        String CodigoFipe,
        String MesReferencia,
        String SiglaCombustivel
) {
}