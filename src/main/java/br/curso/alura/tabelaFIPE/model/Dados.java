package br.curso.alura.tabelaFIPE.model;

import com.fasterxml.jackson.annotation.JsonAlias;

public record Dados(
        @JsonAlias("codigo")
        Object codigo,

        @JsonAlias("nome")
        String nome
) {

    public String codigoTexto() {
        return codigo.toString();
    }
}