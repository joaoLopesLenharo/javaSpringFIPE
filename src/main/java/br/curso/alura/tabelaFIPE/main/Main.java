package br.curso.alura.tabelaFIPE.main;

import br.curso.alura.tabelaFIPE.model.*;
import br.curso.alura.tabelaFIPE.service.ConsumoApi;
import br.curso.alura.tabelaFIPE.service.ConverteDados;

import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main {

    private final Scanner leitura = new Scanner(System.in);
    private final ConsumoApi consumo = new ConsumoApi();
    private final ConverteDados conversor = new ConverteDados();

    private final String URL_BASE =
            "https://parallelum.com.br/fipe/api/v1/";

    public void exibeMenu() {

        String menu = """
                ==========================
                CONSULTA TABELA FIPE
                ==========================

                Carro
                Moto
                Caminhão

                Digite a opção:
                """;

        System.out.println(menu);

        String opcao = leitura.nextLine();

        String tipoVeiculo;

        if (opcao.toLowerCase().contains("carr")) {
            tipoVeiculo = "carros";
        } else if (opcao.toLowerCase().contains("mot")) {
            tipoVeiculo = "motos";
        } else if (opcao.toLowerCase().contains("cam")) {
            tipoVeiculo = "caminhoes";
        } else {
            System.out.println("Opção inválida.");
            return;
        }

        // MARCAS

        String endereco =
                URL_BASE + tipoVeiculo + "/marcas";

        String json =
                consumo.obterDados(endereco);

        List<Marca> marcas =
                conversor.obterLista(json, Marca.class);

        System.out.println("\n===== MARCAS =====\n");

        marcas.stream()
                .sorted(Comparator.comparing(
                        m -> Integer.parseInt(m.codigo())))
                .forEach(m ->
                        System.out.println(
                                m.codigo() + " - " + m.nome()));

        System.out.println("\nDigite o código da marca:");

        String codigoMarca = leitura.nextLine();

        // MODELOS

        endereco =
                URL_BASE +
                        tipoVeiculo +
                        "/marcas/" +
                        codigoMarca +
                        "/modelos";

        json = consumo.obterDados(endereco);

        Modelos modelos =
                conversor.obterDados(
                        json,
                        Modelos.class);

        System.out.println("\n===== MODELOS =====\n");

        modelos.modelos()
                .stream()
                .sorted(Comparator.comparing(
                        Modelo::codigo))
                .forEach(m ->
                        System.out.println(
                                m.codigo() + " - " + m.nome()));

        System.out.println("\nDigite o código do modelo:");

        String codigoModelo =
                leitura.nextLine();

        // ANOS

        endereco =
                URL_BASE +
                        tipoVeiculo +
                        "/marcas/" +
                        codigoMarca +
                        "/modelos/" +
                        codigoModelo +
                        "/anos";

        json = consumo.obterDados(endereco);

        List<Ano> anos =
                conversor.obterLista(
                        json,
                        Ano.class);

        System.out.println("\n===== ANOS =====\n");

        anos.forEach(a ->
                System.out.println(
                        a.codigo() + " - " + a.nome()));

        System.out.println("\nDigite o código do ano:");

        String codigoAno =
                leitura.nextLine();

        // RESULTADO FINAL

        endereco =
                URL_BASE +
                        tipoVeiculo +
                        "/marcas/" +
                        codigoMarca +
                        "/modelos/" +
                        codigoModelo +
                        "/anos/" +
                        codigoAno;

        json = consumo.obterDados(endereco);

        Veiculo veiculo =
                conversor.obterDados(
                        json,
                        Veiculo.class);

        System.out.println("\n=======================");
        System.out.println("RESULTADO FIPE");
        System.out.println("=======================");

        System.out.println("Marca: "
                + veiculo.Marca());

        System.out.println("Modelo: "
                + veiculo.Modelo());

        System.out.println("Ano: "
                + veiculo.AnoModelo());

        System.out.println("Combustível: "
                + veiculo.Combustivel());

        System.out.println("Valor: "
                + veiculo.Valor());

        System.out.println("Código FIPE: "
                + veiculo.CodigoFipe());

        System.out.println("Referência: "
                + veiculo.MesReferencia());
    }
}