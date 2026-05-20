package utilizandoVetor;

import java.util.ArrayList;
import java.util.Scanner;

public class Vet07_Ativ05 {

	public static void main(String[] args) {

		 Scanner entrada = new Scanner(System.in);
	        ArrayList<Integer> numeros = new ArrayList<>();

	        for (int i = 0; i < 5; i++) {

	            System.out.print("Digite um número inteiro: ");
	            int valor = entrada.nextInt();

	            numeros.add(valor);
	        }

	        System.out.println("\nNúmeros pares:");

	        for (int numero : numeros) {

	            if (numero % 2 == 0) {
	                System.out.println(numero);
	            }
	        }

	        entrada.close();
	    }
	}

