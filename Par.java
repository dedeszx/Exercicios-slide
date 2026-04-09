// Davi Augusto Domingos da Silva Alves
// RA 1261944157
import java.util.Scanner;
public class Par {
    public static boolean ehPar(int numero) {
        if (numero % 2 == 0) {
            System.out.println(numero + " é par");
            return true;
        } else {
            System.out.println(numero + " é impar");
            return false;
        }
    }
    public static void main(String[] args) throws Exception {
        int n1 ;
        Scanner entrada = new Scanner(System.in);
        System.out.println("Programa para verificar se o numero é impar ou par");
        System.out.println("Digite um número: ");
        n1 = entrada.nextInt();
         ehPar (n1) ;
        entrada.close();
    }
}
