package utilizandoVetor;

import java.util.Scanner;

public class Vet05_Ativ03 {
	

	public static void main(String[] args) {

		 Scanner entrada = new Scanner(System.in);
	        int[] vetorA = new int[5];
	        int[] vetorB = new int[5];
	        int[] vetorC = new int[10];

	        for (int i = 0; i < 5; i++) {
	            System.out.print("Digite um valor para o vetor A: ");
	            vetorA[i] = entrada.nextInt();
	        }

	        for (int i = 0; i < 5; i++) {
	            System.out.print("Digite um valor para o vetor B: ");
	            vetorB[i] = entrada.nextInt();
	        }

	        for (int i = 0; i < 5; i++) {
	            vetorC[i] = vetorA[i];
	        }

	        for (int i = 0; i < 5; i++) {
	            vetorC[i + 5] = vetorB[i];
	        }

	        System.out.println("\nVetor A:");
	        for (int i = 0; i < 5; i++) {
	            System.out.println(vetorA[i]);
	        }

	        System.out.println("\nVetor B:");
	        for (int i = 0; i < 5; i++) {
	            System.out.println(vetorB[i]);
	        }

	        System.out.println("\nVetor C:");
	        for (int i = 0; i < 10; i++) {
	            System.out.println(vetorC[i]);
	        }

	        entrada.close();
	    }
	
	}

