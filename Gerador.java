import edu.princeton.cs.algs4.Out;
import edu.princeton.cs.algs4.StdRandom;

public class Gerador {
    public static void main(String[] args) {
        Out arquivo = new Out("numeros.txt");

        for (int i = 0; i < 1000; i++) {
            int numero = StdRandom.uniformInt(10000);
            arquivo.println(numero);
        }

        arquivo.close();
    }
}