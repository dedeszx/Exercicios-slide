// Davi Augusto Domingos da Silva Alves
// RA 1261944157
import java.util.Scanner;
public class Motor {
    public static double calculoimc(double peso , double altura ){
        return peso / (altura*altura) ;
    }
    public static double classificarimc(double imc ){
        if (imc < 19) {
        System.out.println("Baixo peso");
        } else if (imc < 25) {
        System.out.println("Peso normal");
        } else if (imc < 30) {
        System.out.println("Sobrepeso");
        } else {
        System.out.println("Obeso");
        }
        return imc;
    }
    public static void main(String[] args) throws Exception {
        Scanner entrada = new Scanner(System.in);
        double altura ;
        double peso ;
        System.out.println("Programa para calcular IMC ");
        System.out.printf("\nDigite sua Altura: ");
        altura = entrada.nextDouble();
        System.out.printf("\nDigite seu peso: ");
        peso = entrada.nextDouble();
        double resultado = calculoimc(peso, altura);
        System.out.println("Seu IMC é: " + classificarimc(resultado));
        entrada.close();

    }
}
