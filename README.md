# StructureJava — Estruturas de Dados em Java

Biblioteca acadêmica de estruturas de dados implementadas do zero em Java, sem usar as coleções prontas do `java.util`. Projeto desenvolvido na disciplina de Estruturas de Dados do curso de Análise e Desenvolvimento de Sistemas da Uniube.

## Estruturas implementadas

Todas as estruturas são genéricas (`<T>`), ou seja, funcionam com qualquer tipo de dado.

- **SinglyLinkedList** — lista simplesmente encadeada, com inserção ordenada, inversão e concatenação de listas
- **DoublyLinkedList** — lista duplamente encadeada, com inserção no fim e inversão
- **Stack** — pilha (LIFO), implementada por composição sobre a lista simples, com `push`, `pop` e `peek`
- **Queue** — fila (FIFO), com `enqueue`, `dequeue` e `peek`
- **Deque** — fila de duas pontas, com inserção e remoção no início e no fim

A classe `Main` demonstra e valida o uso de cada estrutura no console, incluindo o tratamento de acesso inválido: buscar um índice inexistente retorna `null` e registra o erro, em vez de quebrar o programa com uma exceção.

## Tecnologias

- Java 17
- Maven
- Nenhuma dependência externa

## Estrutura do projeto

```text
StructureJava/
├── pom.xml
└── src/main/java/br/edu/uniube/structurejava/
    ├── SinglyLinkedList.java
    ├── DoublyLinkedList.java
    ├── Stack.java
    ├── Queue.java
    ├── Deque.java
    └── Main.java
```

## Como compilar e rodar

Pré-requisitos: JDK 17 e Maven instalados.

```bash
git clone https://github.com/pedroab03/StructureJava.git
cd StructureJava
mvn compile
java -cp target/classes br.edu.uniube.structurejava.Main
```

A saída no console mostra, em sequência, os testes da lista simples, da lista duplamente encadeada, da pilha, da fila, do deque e do tratamento de índice inválido.

## O que este projeto demonstra

- Implementação manual de estruturas de dados clássicas, entendendo ponteiros/referências e custo de cada operação
- Uso de generics em Java
- Composição de estruturas: pilha e fila construídas sobre a lista encadeada
- Tratamento defensivo de erros sem lançar exceções inesperadas
- Organização de projeto com Maven e pacotes

## Próximos passos

- Testes automatizados com JUnit
- Novas estruturas: árvore binária de busca e tabela hash
- Análise de complexidade (Big O) de cada operação na documentação

## Autor

**Pedro Abilio Nascimento Monteiro** — estudante de Análise e Desenvolvimento de Sistemas na Uniube, Uberlândia/MG.

- GitHub: https://github.com/pedroab03
- LinkedIn: https://www.linkedin.com/in/pedroabilionm/
