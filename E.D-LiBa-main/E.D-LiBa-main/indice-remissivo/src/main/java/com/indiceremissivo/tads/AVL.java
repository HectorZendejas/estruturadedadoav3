package com.indiceremissivo.tads;

// Árvore AVL (balanceada automaticamente)
public class AVL {
    
    private class No {
        Palavra palavra;
        No esquerda;
        No direita;
        int altura;
        
        No(Palavra palavra) {
            this.palavra = palavra;
            this.altura = 1;
        }
    }
    
    private No raiz;
    
    public AVL() {
        this.raiz = null;
    }
    
    // Interface pública: balanceia automaticamente a árvore após cada inserção.
    public void inserir(Palavra palavra) {
        raiz = inserirRecursivo(raiz, palavra);
    }
    
    // Caminha recursivamente, insere a palavra e ajusta rotações para manter o balanceamento.
    private No inserirRecursivo(No atual, Palavra palavra) {
        if (atual == null) {
            return new No(palavra);
        }
        
        int comparacao = palavra.compararCom(atual.palavra.getTexto());
        
        if (comparacao < 0) {
            atual.esquerda = inserirRecursivo(atual.esquerda, palavra);
        } else if (comparacao > 0) {
            atual.direita = inserirRecursivo(atual.direita, palavra);
        } else {
            return atual;
        }
        
        atual.altura = 1 + Math.max(altura(atual.esquerda), altura(atual.direita));
        
        int balance = getBalance(atual);
        
        // Rotação direita
        if (balance > 1 && palavra.compararCom(atual.esquerda.palavra.getTexto()) < 0) {
            return rotacaoDireita(atual);
        }
        
        // Rotação esquerda
        if (balance < -1 && palavra.compararCom(atual.direita.palavra.getTexto()) > 0) {
            return rotacaoEsquerda(atual);
        }
        
        // Rotação esquerda-direita
        if (balance > 1 && palavra.compararCom(atual.esquerda.palavra.getTexto()) > 0) {
            atual.esquerda = rotacaoEsquerda(atual.esquerda);
            return rotacaoDireita(atual);
        }
        
        // Rotação direita-esquerda
        if (balance < -1 && palavra.compararCom(atual.direita.palavra.getTexto()) < 0) {
            atual.direita = rotacaoDireita(atual.direita);
            return rotacaoEsquerda(atual);
        }
        
        return atual;
    }
    
    // Utilitário para evitar NPE ao calcular alturas.
    private int altura(No no) {
        return (no == null) ? 0 : no.altura;
    }
    
    // Diferença entre alturas da esquerda e direita: critério para rotações.
    private int getBalance(No no) {
        return (no == null) ? 0 : altura(no.esquerda) - altura(no.direita);
    }
    
    // Rotação simples à direita (caso esquerda-esquerda).
    private No rotacaoDireita(No y) {
        No x = y.esquerda;
        No T2 = x.direita;
        
        x.direita = y;
        y.esquerda = T2;
        
        y.altura = 1 + Math.max(altura(y.esquerda), altura(y.direita));
        x.altura = 1 + Math.max(altura(x.esquerda), altura(x.direita));
        
        return x;
    }
    
    // Rotação simples à esquerda (caso direita-direita).
    private No rotacaoEsquerda(No x) {
        No y = x.direita;
        No T2 = y.esquerda;
        
        y.esquerda = x;
        x.direita = T2;
        
        x.altura = 1 + Math.max(altura(x.esquerda), altura(x.direita));
        y.altura = 1 + Math.max(altura(y.esquerda), altura(y.direita));
        
        return y;
    }
    
    // Busca binária clássica com comparação case-insensitive.
    public Palavra buscar(String texto) {
        return buscarRecursivo(raiz, texto);
    }
    
    private Palavra buscarRecursivo(No atual, String texto) {
        if (atual == null) {
            return null;
        }
        
        int comparacao = texto.toLowerCase().compareTo(atual.palavra.getTexto().toLowerCase());
        
        if (comparacao == 0) {
            return atual.palavra;
        } else if (comparacao < 0) {
            return buscarRecursivo(atual.esquerda, texto);
        } else {
            return buscarRecursivo(atual.direita, texto);
        }
    }
    
    // Gera uma string ordenada alfabeticamente para compor o índice.
    public String percorrerEmOrdem() {
        StringBuilder resultado = new StringBuilder();
        percorrerEmOrdemRecursivo(raiz, resultado);
        return resultado.toString();
    }
    
    private void percorrerEmOrdemRecursivo(No atual, StringBuilder resultado) {
        if (atual != null) {
            percorrerEmOrdemRecursivo(atual.esquerda, resultado);
            resultado.append(atual.palavra.toString()).append("\n");
            percorrerEmOrdemRecursivo(atual.direita, resultado);
        }
    }
    
    public boolean estaVazia() {
        return raiz == null;
    }
}
