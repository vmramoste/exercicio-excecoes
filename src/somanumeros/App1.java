/*
 * Exercício: Somar dois números com tratamento de entrada inválida
 * Recebe dois números do usuário; se a entrada não for numérica, assume valor 10
 * Demonstra tratamento básico de exceções e conversão de String para double
 */

package somanumeros;
import java.util.Scanner;

public class App1 {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        double numero1, numero2;
        numero1 = readNumber(scanner);
        numero2 = readNumber(scanner);
        System.out.println("A soma é: " + Soma.somar(numero1, numero2));
    }

    private static double readNumber(Scanner scanner){

        System.out.println("Digite o número: ");
        String linha = scanner.nextLine();
        try{
            return Double.parseDouble(linha);
        }catch (NumberFormatException e){
            System.out.println("ASSUMINDO VALOR 10.");
            return 10;
        }
    }
}
