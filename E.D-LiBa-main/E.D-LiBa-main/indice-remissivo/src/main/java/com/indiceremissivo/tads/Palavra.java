package com.indiceremissivo.tads;

// Classe que representa uma palavra e em quais linhas ela aparece
public class Palavra {
    
    private String texto;
    private ListaEncadeada linhas;
    
    public Palavra(String texto) {
        this.texto = texto.toLowerCase();
        this.linhas = new ListaEncadeada();
    }
    
    // Registra uma nova ocorrência preservando a ordem de leitura.
    public void adicionarLinha(int numeroLinha) {
        linhas.adicionar(numeroLinha);
    }
    
    public String getTexto() {
        return texto;
    }
    
    // Comparação case-insensitive usada pela AVL para ordenar os nós.
    public int compararCom(String outraPalavra) {
        return this.texto.compareTo(outraPalavra.toLowerCase());
    }
    
    @Override
    public String toString() {
        return texto + ": " + linhas.obterLinhas();
    }
}
