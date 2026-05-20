package utilizandoVetor;

import java.util.Scanner;

public class Vet04_Ativ02 {
	public static void main(String[] args) {
		
		Scanner s = new Scanner(System.in);
        int[] v = new int[5];
        int soma = 0;

        for (int i = 0; i < 5; i++) {
            System.out.print("Valor: ");
            v[i] = s.nextInt();
            soma += v[i];
        }

        if (soma > 30) {
            System.out.println("Soma: " + soma);
	}
	}}

		
	