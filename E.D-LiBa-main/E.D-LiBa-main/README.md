# Projeto: Índice Remissivo (Estrutura de Dados)

Este projeto é a avaliação AV3 da disciplina de Estrutura de Dados. O objetivo é implementar um programa que gera um índice remissivo a partir de um texto e uma lista de palavras-chave.

## 📋 O que foi implementado

✅ **Estruturas de Dados (TADs) - Todas implementadas do zero:**
- ✅ Lista Encadeada (`ListaEncadeada.java`)
- ✅ Classe Palavra (`Palavra.java`)
- ✅ Árvore AVL Balanceada (`AVL.java`)
- ✅ Tabela Hash (`TabelaHash.java`)
- ✅ Programa Principal (`Main.java`)

✅ **Funcionalidades:**
- Leitura de arquivo de texto
- Processamento de palavras
- Geração de índice remissivo
- Suporte a palavras-chave específicas
- Geração de arquivo de saída

## 🚀 Como usar

### Passo 1: Compilar
```bash
cd indice-remissivo
javac -encoding UTF-8 -d bin src/main/java/com/indiceremissivo/tads/*.java src/main/java/com/indiceremissivo/Main.java
```

### Passo 2: Executar
```bash
java -cp bin com.indiceremissivo.Main
```

### Passo 3: Ver resultados
O índice será salvo em `src/main/resources/indice_remissivo.txt`

## 📂 Estrutura do Projeto

```
E.D-LiBa/
├── README.md
└── indice-remissivo/
    ├── src/
    │   └── main/
    │       ├── java/
    │       │   └── com/
    │       │       └── indiceremissivo/
    │       │           ├── Main.java
    │       │           └── tads/
    │       │               ├── ListaEncadeada.java
    │       │               ├── Palavra.java
    │       │               ├── AVL.java
    │       │               └── TabelaHash.java
    │       └── resources/
    │           ├── texto_principal.txt    (ENTRADA)
    │           ├── palavras_chave.txt     (ENTRADA)
    │           └── indice_remissivo.txt   (SAÍDA)
    └── bin/                               (arquivos compilados)
```

## 🏗️ Arquitetura da Solução

O programa usa uma combinação de 3 estruturas:

1. **Tabela Hash** → Usa a primeira letra como chave (26 posições: a-z)
2. **AVL (Árvore Balanceada)** → Cada posição da hash contém uma árvore AVL auto-balanceada que organiza as palavras
3. **Lista Encadeada** → Cada palavra tem uma lista com os números das linhas

```
Tabela Hash [A-Z]
    ↓
  [j] → AVL (auto-balanceada)
          ↓
        "java" → Lista: [1 → 3 → 5 → 12]
```

## 📖 Documentação

- **`EXPLICACAO_CODIGO.md`** - Explicação completa para pessoas leigas de como tudo funciona
- **`COMO_EXECUTAR.md`** - Guia detalhado de compilação e execução

## ✏️ Personalizando

### Editar o texto
Edite `indice-remissivo/src/main/resources/texto_principal.txt` com seu conteúdo.

### Editar palavras-chave
Edite `indice-remissivo/src/main/resources/palavras_chave.txt` com as palavras que deseja buscar.
- Deixe **vazio** para gerar índice de TODAS as palavras do texto.

## 🎯 Exemplo de Saída

```
=== ÍNDICE REMISSIVO (PALAVRAS-CHAVE) ===

java: 1, 2, 3, 4, 9, 10
programação: 1, 3, 4, 9
estruturas: 4, 5
dados: 4, 6
árvore: 6
tabela: 7
hash: 5, 7
linguagem: 1, 2, 10
objetos: 1, 9
```

## � Requisitos

- Java JDK 8 ou superior
- Nenhuma biblioteca externa (tudo implementado do zero!)

## 📝 Características Técnicas

- **Sem bibliotecas prontas**: Não usa `HashMap`, `LinkedList`, `TreeMap` do Java
- **Implementação própria**: Todas as estruturas foram criadas manualmente
- **Árvore AVL**: Auto-balanceada com rotações automáticas (simples e duplas)
- **Complexidade**:
  - Inserção na Tabela Hash: O(log n) **garantido** pela AVL balanceada
  - Busca: O(log n) **garantido**
  - Percurso em ordem: O(n)
  - Balanceamento: O(log n) através de rotações

## 👨‍💻 Autor

Projeto desenvolvido para a disciplina de Estrutura de Dados.
