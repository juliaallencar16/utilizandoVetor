package utilizandoVetor;

import java.util.ArrayList;
import java.util.Scanner;

public class Vet06_Ativ04 {

	public static void main(String[] args) {

		 Scanner entrada = new Scanner(System.in);

	        ArrayList<Integer> numeros = new ArrayList<>();
	        int soma = 0;

	        for (int i = 0; i < 5; i++) {
	            System.out.print("Digite um número: ");
	            int valor = entrada.nextInt();

	            numeros.add(valor);

	            soma = soma + valor;
	        }

	        System.out.println("A soma dos números é: " + soma);

	        entrada.close();
	    }
	
}
