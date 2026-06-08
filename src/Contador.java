package src;
import java.util.Scanner;
import src.exceptions.ParametrosInvalidosException;

public class Contador {
    static int num1;
    static int num2;
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("Digite o primeiro parâmetro: ");
        num1 = scanner.nextInt();
        System.out.println("Digite o segundo parâmetro: ");
        num2 = scanner.nextInt();

        try {
            contar(num1, num2);
        }catch (ParametrosInvalidosException ex){
            System.out.println(ex.getMessage());
        }
    }


    static void contar(int parametroUm, int parametroDois) throws ParametrosInvalidosException {
        verifyNum(num1, num2);
        int contagem = num2 - num1;


        for(int i = 1; i <= contagem ; i++){
            num1 += 1;
            System.out.println("Imprimindo numero " + num1);
        }
    }

    static void verifyNum(int a, int b){
        if (a >= b)
            throw new ParametrosInvalidosException("O primeiro é maior ou igual ao segundo");
    }
}