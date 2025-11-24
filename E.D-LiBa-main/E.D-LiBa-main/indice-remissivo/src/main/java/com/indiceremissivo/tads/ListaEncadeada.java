package com.indiceremissivo.tads;

// Lista Encadeada para armazenar números de linhas
public class ListaEncadeada {
    
    private class No {
        int numeroLinha;
        No proximo;
        
        No(int numeroLinha) {
            this.numeroLinha = numeroLinha;
            this.proximo = null;
        }
    }
    
    private No inicio;
    
    public ListaEncadeada() {
        this.inicio = null;
    }
    
    // Insere a linha no fim preservando a ordem de leitura do texto.
    public void adicionar(int numeroLinha) {
        No novoNo = new No(numeroLinha);
        
        if (inicio == null) {
            inicio = novoNo;
            return;
        }
        
        No atual = inicio;
        while (atual.proximo != null) {
            atual = atual.proximo;
        }
        atual.proximo = novoNo;
    }
    
    // Concatena todos os números armazenados separados por vírgula.
    public String obterLinhas() {
        if (inicio == null) {
            return "";
        }
        
        StringBuilder resultado = new StringBuilder();
        No atual = inicio;
        
        while (atual != null) {
            resultado.append(atual.numeroLinha);
            if (atual.proximo != null) {
                resultado.append(", ");
            }
            atual = atual.proximo;
        }
        
        return resultado.toString();
    }
    
    public boolean estaVazia() {
        return inicio == null;
    }
}
