import java.util.Scanner;

public class Main{

    public static void main(String args[]){

        Scanner scanf = new Scanner(System.in);

        int tam = scanf.nextInt();
        int filaNumero[] = new int[tam];


        for (int i = 0; i < tam; i++) {
            filaNumero[i] = scanf.nextInt();
            

        }
        int consecutivos = 1;
        int maior = 0;

        for (int i = 0; i < filaNumero.length -1; i++) {
            if(filaNumero[i] == filaNumero[i + 1]){
                consecutivos++;
                if(consecutivos > maior){
                     maior = consecutivos;
                }
            }else{
                if(consecutivos > maior){
                    maior = consecutivos;
                }
                consecutivos = 1;
            }


        }

        System.out.printf("%d\n", maior);



    }

}