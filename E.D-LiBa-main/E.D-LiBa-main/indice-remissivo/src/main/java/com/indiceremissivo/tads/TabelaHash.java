package com.indiceremissivo.tads;

// Tabela Hash - usa a primeira letra da palavra como chave
public class TabelaHash {
    
    private AVL[] tabela;
    
    public TabelaHash() {
        tabela = new AVL[26];
        for (int i = 0; i < 26; i++) {
            tabela[i] = new AVL();
        }
    }
    
    // Usa a primeira letra minúscula para mapear palavras para uma posição fixa (0-25).
    private int calcularHash(String palavra) {
        char primeiraLetra = palavra.toLowerCase().charAt(0);
        if (primeiraLetra >= 'a' && primeiraLetra <= 'z') {
            return primeiraLetra - 'a';
        }
        return 0;
    }
    
    // Insere a palavra (ou adiciona nova linha se já existir) mantendo a AVL ordenada.
    public void inserir(String texto, int numeroLinha) {
        int indice = calcularHash(texto);
        Palavra palavraExistente = tabela[indice].buscar(texto);
        
        if (palavraExistente != null) {
            palavraExistente.adicionarLinha(numeroLinha);
        } else {
            Palavra novaPalavra = new Palavra(texto);
            novaPalavra.adicionarLinha(numeroLinha);
            tabela[indice].inserir(novaPalavra);
        }
    }
    
    // Consulta direta: calcula o slot e delega para a AVL correspondente.
    public Palavra buscar(String palavra) {
        int indice = calcularHash(palavra);
        return tabela[indice].buscar(palavra);
    }
    
    // Percorre todas as letras e concatena os percursos em ordem das AVLs.
    public String gerarIndiceRemissivo() {
        StringBuilder resultado = new StringBuilder();
        resultado.append("INDICE REMISSIVO\n\n");
        
        for (int i = 0; i < 26; i++) {
            String conteudo = tabela[i].percorrerEmOrdem();
            if (!conteudo.isEmpty()) {
                char letra = (char) ('A' + i);
                resultado.append("-- ").append(letra).append(" --\n");
                resultado.append(conteudo).append("\n");
            }
        }
        
        return resultado.toString();
    }
    
    // Monta o índice apenas das palavras solicitadas, preservando a ordem fornecida.
    public String gerarIndicePalavrasChave(String[] palavrasChave) {
        StringBuilder resultado = new StringBuilder();
        resultado.append("INDICE REMISSIVO (PALAVRAS-CHAVE)\n\n");
        
        for (String palavraChave : palavrasChave) {
            Palavra palavra = buscar(palavraChave);
            if (palavra != null) {
                resultado.append(palavra.toString()).append("\n");
            }
        }
        
        return resultado.toString();
    }
}
