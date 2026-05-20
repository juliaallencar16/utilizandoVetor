package utilizandoVetor;

import java.util.ArrayList;
import java.util.Scanner;

public class Vet08_Ativ06 {

	public static void main(String[] args) {

		
		
		 Scanner entrada = new Scanner(System.in);
	        ArrayList<Integer> numeros = new ArrayList<>();

	        boolean todosPositivos = true;

	        for (int i = 0; i < 5; i++) {
	            System.out.print("Digite um número: ");
	            int valor = entrada.nextInt();

	            numeros.add(valor);

	            if (valor < 0) {
	                todosPositivos = false;
	            }
	        }

	        if (todosPositivos) {
	            System.out.println("Todos os números são positivos.");
	        } else {
	            System.out.println("Existem números negativos.");
	        }

	        entrada.close();

	}

}
