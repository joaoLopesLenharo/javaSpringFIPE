package br.curso.alura.tabelaFIPE.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Modelos(
        List<Modelo> modelos,
        List<Ano> anos
) {
}