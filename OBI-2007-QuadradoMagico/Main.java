import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {
        Scanner scanf = new Scanner(System.in);
        int tam = scanf.nextInt();

        int matriz[][] = new int[tam][tam];

        for (int i = 0; i < matriz.length; i++) {
            
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[i][j] = scanf.nextInt();
            }

        }

            
        System.out.printf("%d", checaMatriza(matriz));

        
            
        

        
    }
    

    public static int checaMatriza(int matriz[][]){

        int def = 0;
        int comp = 0;

        for (int i = 0; i < matriz.length; i++) {
            def += matriz[0][i];
        }
       


        for (int i = 0; i < matriz.length; i++) {
            
            for (int j = 0; j < matriz[i].length; j++) {
                comp += matriz[i][j];
            }
            
            if (comp != def) return -1;
            comp = 0;
        }

        comp = 0;

        for (int i = 0; i < matriz.length; i++) {
            
            for (int j = 0; j < matriz[i].length; j++) {
                
                 comp += matriz [j][i];
            }
            
            if (comp != def) return -1;
            comp = 0;
        }

        for (int i = 0; i < matriz.length; i++) {
            
            comp += matriz[i][i];
        }
    
        if (comp != def) return -1;          
    
        comp = 0;

        int j = 0;
		for(int i = matriz.length - 1; i >= 0; i--) {
			
			comp += matriz[i][j];
			j++;
		}

        if(comp != def) return -1;


        return def;

    }
    
}