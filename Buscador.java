import java.util.Arrays;

public class Buscador {

    public static int buscador(int chave, int[] a) {
        return buscador(chave, a, 0, a.length - 1); //recursão: chave, lista, inicio da lista e final da lista
    }

    public static int buscador(int chave, int[] lista, int inicioLista, int finalLista) { 
        if (inicioLista > finalLista) {
            return -1; //encerra o programa
        }

        int med = inicioLista + (finalLista - inicioLista) / 2;  // pega ponto medio da lista

        if (chave < lista[med]) {
            return buscador(chave, lista, inicioLista, med - 1);
        } else if (chave > lista[med]) {
            return buscador(chave, lista, med + 1, finalLista);
        } else {
            return med; // Esse else é acionado quando as condiçoes chamam os medodos
        }
    }

    public static void main(String[] args) {
        int[] lista = {45, 3, 567, 1, 5674, 6, 4, 0, 78, 56, 234, 11, 2, 7};
        Arrays.sort(lista);

        System.out.println("Lista ordenada: " + Arrays.toString(lista));
        System.out.println("Índice do 78:   " + buscador(78, lista));

        // --- MEDIÇÃO REAL (100.000 buscas) ---
        long inicio = System.nanoTime();
        for (int i = 0; i < 100_000; i++) {
            buscador(78, lista);
        }
        long tempo = System.nanoTime() - inicio;

        System.out.println("Tempo Busca Binária Recursiva (100k): " + tempo + " ns");
    }
}