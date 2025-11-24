package com.indiceremissivo;

import com.indiceremissivo.tads.TabelaHash;
import java.io.*;
import java.util.Scanner;

public class Main {
    
    // Programa principal: lê arquivos de entrada, gera o índice e salva o resultado.
    
    public static void main(String[] args) {
        System.out.println("Gerador de Indice Remissivo\n");
        
        TabelaHash tabelaHash = new TabelaHash();
        
        String caminhoTexto = encontrarArquivo("texto_principal.txt");
        String caminhoPalavrasChave = encontrarArquivo("palavras_chave.txt");
        String caminhoSaida = caminhoTexto.replace("texto_principal.txt", "indice_remissivo.txt");
        
        System.out.println("Lendo texto principal...");
        lerTexto(tabelaHash, caminhoTexto);
        
        System.out.println("Lendo palavras-chave...");
        String[] palavrasChave = lerPalavrasChave(caminhoPalavrasChave);
        
        System.out.println("Gerando indice...\n");
        String indice;
        
        if (palavrasChave.length > 0) {
            indice = tabelaHash.gerarIndicePalavrasChave(palavrasChave);
        } else {
            indice = tabelaHash.gerarIndiceRemissivo();
        }
        
        System.out.println(indice);
        
        salvarArquivo(indice, caminhoSaida);
        System.out.println("\nIndice salvo em: " + caminhoSaida);
    }
    
    // Permite executar a aplicação de diferentes diretórios/IDEs tentando várias localizações possíveis.
    private static String encontrarArquivo(String nomeArquivo) {
        String[] opcoes = {
            "src/main/resources/" + nomeArquivo,
            "indice-remissivo/src/main/resources/" + nomeArquivo,
            "../src/main/resources/" + nomeArquivo
        };
        
        for (String caminho : opcoes) {
            File arquivo = new File(caminho);
            if (arquivo.exists()) {
                return caminho;
            }
        }
        
        return "src/main/resources/" + nomeArquivo;
    }
    
    // Percorre o texto principal, separa palavras válidas e registra linha por linha na tabela.
    private static void lerTexto(TabelaHash tabela, String caminhoArquivo) {
        try {
            File arquivo = new File(caminhoArquivo);
            Scanner scanner = new Scanner(arquivo, "UTF-8");
            int numeroLinha = 1;
            
            while (scanner.hasNextLine()) {
                String linha = scanner.nextLine();
                String[] palavras = linha.split("[\\s.,;:!?()\\[\\]{}\"']+");
                
                for (String palavra : palavras) {
                    palavra = palavra.trim();
                    if (!palavra.isEmpty() && ehPalavraValida(palavra)) {
                        tabela.inserir(palavra, numeroLinha);
                    }
                }
                numeroLinha++;
            }
            
            scanner.close();
            System.out.println((numeroLinha - 1) + " linhas processadas\n");
            
        } catch (FileNotFoundException e) {
            System.out.println("Erro: Arquivo não encontrado: " + caminhoArquivo + "\n");
        }
    }
    
    // Lê o arquivo opcional de palavras-chave e devolve uma lista já sanitizada.
    private static String[] lerPalavrasChave(String caminhoArquivo) {
        try {
            File arquivo = new File(caminhoArquivo);
            Scanner scanner = new Scanner(arquivo, "UTF-8");
            StringBuilder palavras = new StringBuilder();
            
            while (scanner.hasNextLine()) {
                String linha = scanner.nextLine().trim();
                if (!linha.isEmpty()) {
                    palavras.append(linha).append(" ");
                }
            }
            
            scanner.close();
            
            if (palavras.length() > 0) {
                String[] array = palavras.toString().trim().split("[\\s,;]+");
                System.out.println(array.length + " palavras-chave encontradas\n");
                return array;
            }
            
        } catch (FileNotFoundException e) {
            System.out.println("Gerando indice completo (arquivo de palavras-chave não encontrado: " + caminhoArquivo + ")\n");
        }
        
        return new String[0];
    }

    // Garante que apenas palavras alfabéticas (sem números/pontuação) sejam inseridas no índice.
    private static boolean ehPalavraValida(String palavra) {
        if (palavra.length() == 0) {
            return false;
        }
        
        for (int i = 0; i < palavra.length(); i++) {
            if (!Character.isLetter(palavra.charAt(i))) {
                return false;
            }
        }
        
        return true;
    }
    
    // Persiste o índice em disco, criando diretórios se necessário.
    private static void salvarArquivo(String conteudo, String caminhoArquivo) {
        try {
            File arquivo = new File(caminhoArquivo);
            File parent = arquivo.getParentFile();
            if (parent != null && !parent.exists()) {
                boolean created = parent.mkdirs();
                if (!created) {
                    System.out.println("Aviso: não foi possível criar diretório: " + parent.getPath());
                }
            }

            try (FileWriter escritor = new FileWriter(arquivo)) {
                escritor.write(conteudo);
            }
        } catch (IOException e) {
            System.out.println("Erro ao salvar: " + caminhoArquivo + " (" + e.getMessage() + ")");
        }
    }
}
