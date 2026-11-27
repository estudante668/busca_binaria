import java.util.Arrays;

public class BinarySearch {

    public static void main(String[] args) {

        int[] lista = {45, 3, 567, 1, 5674, 6, 4, 0, 78, 56, 234, 11, 2, 7};
       int sum = 0;
        for (int i = 0; i < lista.length; i++) {
                  if(lista[i] < 3){
                   sum += lista[i];
                  System.out.println("Valores menores que 3 capturados na posiçao: " + i);
                  }
            //System.out.println(lista[i]);
        }
         System.out.println("Quantidade de valores capturados: " + sum);
        for (int i = 0; i < lista.length; i++) {
               if(lista[i] < 3){
       
                  System.out.println("Valores: " + lista[i]);
                
             }}
    }
}





