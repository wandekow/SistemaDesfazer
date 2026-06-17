# Sistema de Desfazer de um Editor de Texto

Aplicacao Java de console que simula o historico de acoes de um editor de texto.
O programa permite registrar acoes e desfazer sempre a ultima acao realizada.

## Tema

Um editor de texto precisa armazenar as acoes feitas pelo usuario:

- digitar texto;
- apagar texto;
- substituir palavras.

Ao escolher a opcao de desfazer, a ultima acao registrada deve ser removida
primeiro. Esse comportamento segue a regra LIFO: Last In, First Out.

## Estrutura de dados usada

A estrutura ideal para esse problema e a pilha.

O projeto possui duas implementacoes:

- `Pilha`: versao sem estrutura pronta, usando nos encadeados.
- `HistoricoAcoesComStack`: versao refatorada, usando `java.util.Stack`.

## Classe Acao

A classe `Acao` possui:

- descricao da acao;
- horario da acao;
- tipo da acao.

## Como executar

Compile os arquivos:

```bash
javac *.java
```

Execute:

```bash
java Principal
```

Ao iniciar, escolha:

- `1` para executar a versao manual;
- `2` para executar a versao refatorada com estrutura pronta.

## Sugestao para o video

1. Mostrar o codigo da classe `Acao`.
2. Explicar por que o problema usa pilha.
3. Demonstrar a versao manual com a classe `Pilha` e `No`.
4. Executar o programa e registrar tres acoes.
5. Usar a opcao desfazer e mostrar que a ultima acao sai primeiro.
6. Mostrar a versao refatorada `HistoricoAcoesComStack`.
7. Executar novamente usando a implementacao pronta.

## Arquivos principais

- `Acao.java`
- `TipoAcao.java`
- `HistoricoAcoes.java`
- `No.java`
- `Pilha.java`
- `HistoricoAcoesComStack.java`
- `Principal.java`
