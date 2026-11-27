package lista07.exercicio04;

import java.util.Scanner;

public class AcessoArray {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[5];

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Digite o número " + (i + 1) + ": ");
            numeros[i] = sc.nextInt();
        }

        System.out.print("Digite o índice que deseja acessar: ");
        int indice = sc.nextInt();

        try {
            System.out.println("Valor no índice " + indice + ": " + numeros[indice]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Índice inválido! Use um valor entre 0 e " + (numeros.length - 1) + ".");
        }

        sc.close();
    }
}
