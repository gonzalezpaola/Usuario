
import java.util.Scanner;
public class NumeroPar{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("ingresa un numero");
        int numero = sc.nextInt();
      

        if (numero %2 ==0){
            System.out.println("numero par");

        } else if(numero %2 ==1){
            System.out.println("numero es impar");
        }

        
    }
}