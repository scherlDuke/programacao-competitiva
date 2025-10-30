import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanf = new Scanner(System.in);
        
        
        int x = scanf.nextInt();
        int codigo[] = new int[x];
        int rep = 0;
        for (int i = 0; i < x; i++) {
            codigo[i] = scanf.nextInt();



        }

        for (int i = 0; i < codigo.length - 2; i++) {
            if(codigo[i] == 1 && codigo[i + 1] == 0 && codigo[i + 2] == 0) rep++;


        }

        System.out.printf("%d", rep);

        
    }
}
