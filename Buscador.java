import java.util.Arrays;
import edu.princeton.cs.algs4.In;
import edu.princeton.cs.algs4.StdOut;
import edu.princeton.cs.algs4.Stopwatch;

public class Buscador {

    public static int buscador(int chave, int[] a) {
        return buscador(chave, a, 0, a.length - 1);
    }

    public static int buscador(int chave, int[] a, int lo, int hi) {
        if (lo > hi) return -1;
        int med = lo + (hi - lo) / 2;
        if (chave < a[med]) return buscador(chave, a, lo, med - 1);
        else if (chave > a[med]) return buscador(chave, a, med + 1, hi);
        else return med;
    }

    public static void main(String[] args) {
        // 1. Chama o método estático da outra classe para criar o arquivo
        Gerador.gerar("numeros.txt", 1000, 10000);

        // 2. Abre e lê o arquivo recém-criado
        In arquivo = new In("numeros.txt");
        int[] lista = arquivo.readAllInts();

        Arrays.sort(lista);

        Stopwatch relogio = new Stopwatch();
        int indice = buscador(78, lista);
        double tempo = relogio.elapsedTime();

        StdOut.printf("Itens lidos: %d | Índice do 78: %d | Tempo: %.4f s\n",
                      lista.length, indice, tempo);
    }
}