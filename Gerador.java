import edu.princeton.cs.algs4.Out;
import edu.princeton.cs.algs4.StdRandom;

public class Gerador {

    public static void gerar(String nomeArquivo, int quantidade, int limite) {
        Out arquivo = new Out(nomeArquivo);

        for (int i = 0; i < quantidade; i++) {
            int numero = StdRandom.uniformInt(limite);
            arquivo.println(numero);
        }

        arquivo.close();
    }

    public static void main(String[] args) {
        gerar("numeros.txt", 1000, 10000);
    }
}