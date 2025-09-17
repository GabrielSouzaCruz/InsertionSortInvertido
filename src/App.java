import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.*;

public class App {

    public static Pessoa[] vetorDePessoas() {
        return new Pessoa[]{
            new Pessoa("João", LocalDate.of(1990, 1, 1)),
            new Pessoa("Ana", LocalDate.of(1992, 2, 2)),
            new Pessoa("Maria", LocalDate.of(1995, 5, 5)),
            new Pessoa("Pedro", LocalDate.of(1993, 4, 4)),
            new Pessoa("Lucas", LocalDate.of(1991, 6, 6)),
            new Pessoa("Carlos", LocalDate.of(1988, 3, 3)),
            new Pessoa("Maria", LocalDate.of(1990, 7, 7)),   // mesmo nome
            new Pessoa("Maria", LocalDate.of(1992, 8, 8)),   // mesmo nome
            new Pessoa("Felipe", LocalDate.of(1994, 9, 9)),
            new Pessoa("Bruna", LocalDate.of(1989, 10, 10))
        };
    }

    static void mostrarVetorPessoas(Pessoa[] vetor) {
        for (Pessoa p : vetor) {
            System.out.println(p);
        }
        System.out.println("\n");
    }   

    public static Integer[] carregarArquivo(String nomeArquivo) throws IOException {
        List<String> linhas = Files.readAllLines(Paths.get(nomeArquivo));
        Integer[] numeros = new Integer[linhas.size()];
        for (int i = 0; i < linhas.size(); i++) {
            numeros[i] = Integer.parseInt(linhas.get(i).trim());
        }
        return numeros;
    }

    public static void main(String[] args) throws Exception {

        System.out.println("--- Vetor Original ---");
        Pessoa[] vetorOriginal = vetorDePessoas();
        mostrarVetorPessoas(vetorOriginal);

        System.out.println("--- Insertion Sort: Ordem CRESCENTE (por nome) ---");
        Pessoa[] vetorCrescente = vetorDePessoas();
        InsertionSort<Pessoa> insertionSort = new InsertionSort<>();
        
        insertionSort.sort(vetorCrescente, false); 
        mostrarVetorPessoas(vetorCrescente);

        System.out.println("--- Insertion Sort: Ordem DECRESCENTE (por nome) ---");
        Pessoa[] vetorDecrescente = vetorDePessoas(); // Pega um novo vetor para ordenar
        
        insertionSort.sort(vetorDecrescente, true);
        mostrarVetorPessoas(vetorDecrescente);
    }
}