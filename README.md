Com certeza\! Preparei uma versão atualizada do arquivo `README.md`, destacando a nova funcionalidade de ordenação decrescente no `InsertionSort` e adicionando exemplos claros de como utilizá-la.

Aqui está o `README.md` modificado:

-----

# Search and Sort Observer

Este projeto em Java oferece uma rica implementação de diversos algoritmos de ordenação e busca, com um diferencial: o uso do padrão de projeto *Observer* para monitorar e notificar as operações internas dos algoritmos, como comparações e trocas de elementos.

## 📝 Sobre o Projeto

O objetivo principal é fornecer uma ferramenta didática e prática para o estudo e visualização do comportamento de algoritmos clássicos. Através do padrão *Observer*, é possível acompanhar em tempo real cada passo da execução de um algoritmo de ordenação, obtendo *insights* sobre sua eficiência e funcionamento.

## ✨ Funcionalidades

  * **Padrão Observer**: Acompanhe as etapas de ordenação e busca através das classes `SortObserver` e `SearchObserver`.
  * **Ordenação Flexível**: Implementação de algoritmos com suporte para ordenação **crescente** e **decrescente**, oferecendo maior flexibilidade.
  * **Implementação Genérica**: Os algoritmos são implementados com Generics (`<T>`), permitindo que sejam utilizados com qualquer tipo de objeto que implemente a interface `Comparable` ou através de um `Comparator` customizado.
  * **Exemplos Práticos**: A classe `App` demonstra como utilizar os algoritmos com uma classe `Pessoa`, ordenando e buscando por diferentes critérios (nome e data de nascimento).
  * **Leitura de Arquivos**: Carrega dados de arquivos de texto para serem utilizados com os algoritmos.

## 🚀 Algoritmos Implementados

### Algoritmos de Ordenação (`ObservableSort`)

Todos os algoritmos de ordenação estendem a classe `ObservableSort`, que notifica um `SortObserver` sobre comparações, trocas e a conclusão do processo.

  * **Bubble Sort**: Implementação do algoritmo Bubble Sort, incluindo uma versão otimizada.
  * **Insertion Sort**: Implementação do algoritmo Insertion Sort. **Este algoritmo foi aprimorado para suportar ordenação crescente (padrão) e decrescente** através de uma sobrecarga de método.
  * **Selection Sort**: Implementação do algoritmo Selection Sort.
  * **Quick Sort**: Implementação do algoritmo Quick Sort.

### Algoritmos de Busca (`SearchObserver`)

A classe `Busca` implementa algoritmos de busca que notificam um `SearchObserver` sobre as comparações e o resultado da busca.

  * **Busca Linear**: Implementação da busca linear.
  * **Busca Binária**: Implementação da busca binária.

## 💡 Exemplo de Uso: Insertion Sort (Crescente e Decrescente)

A classe `InsertionSort` agora possui métodos sobrecarregados que aceitam um parâmetro booleano para definir a ordem da ordenação.

```java
// Criando a instância do InsertionSort
InsertionSort<Pessoa> insertionSort = new InsertionSort<>();

// Vetor de exemplo
Pessoa[] vetor = App.vetorDePessoas();

// --- Ordenação com a ordem natural (Comparable) ---

// 1. Ordenação CRESCENTE (chamada padrão ou com 'false')
insertionSort.sort(vetor, false); // ou simplesmente insertionSort.sort(vetor);
System.out.println("Vetor em ordem crescente:");
App.mostrarVetorPessoas(vetor);

// 2. Ordenação DECRESCENTE (passando 'true')
insertionSort.sort(vetor, true);
System.out.println("Vetor em ordem decrescente:");
App.mostrarVetorPessoas(vetor);

// --- Ordenação com Comparator customizado ---

// 3. Ordenação DECRESCENTE por data de nascimento
Comparator<Pessoa> comparadorData = (p1, p2) -> p1.getDataNascimento().compareTo(p2.getDataNascimento());
insertionSort.sort(vetor, comparadorData, true);
System.out.println("Vetor em ordem decrescente por data:");
App.mostrarVetorPessoas(vetor);
```

## 📂 Estrutura do Projeto

```
.
├── src/
│   ├── App.java
│   ├── BubbleSort.java
│   ├── Busca.java
│   ├── InsertionSort.java
│   ├── ObservableSort.java
│   ├── Pessoa.java
│   ├── QuickSort.java
│   ├── SearchObserver.java
│   ├── SelectionSort.java
│   └── SortObserver.java
├── bin/
│   └── (arquivos .class compilados)
└── numeros.txt
└── numeros_aleatorios.txt
```

## ⚙️ Como Executar

1.  **Pré-requisitos**:

      * Java Development Kit (JDK) instalado.
      * Git (opcional, para clonar o repositório).

2.  **Clone o repositório (opcional)**:

    ```bash
    git clone https://github.com/GabrielSouzaCruz/SearchObserver.git
    cd SearchObserver
    ```

3.  **Compile o projeto**:
    Navegue até o diretório raiz do projeto e execute o comando de compilação do Java.

    ```bash
    javac -d bin src/*.java
    ```

4.  **Execute a aplicação**:
    A classe `App.java` contém o método `main` para demonstrar o funcionamento dos algoritmos.

    ```bash
    java -cp bin App
    ```

## 🤝 Como Contribuir

Contribuições são sempre bem-vindas\! Se você tem alguma sugestão para melhorar este projeto, sinta-se à vontade para criar um *fork* e submeter um *pull request*.