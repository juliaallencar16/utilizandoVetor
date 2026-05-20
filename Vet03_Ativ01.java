package utilizandoVetor;

import java.util.Scanner;

public class Vet03_Ativ01
{

	public static void main(String[] args) {
		String a[] = new String[5];

		Scanner ler = new Scanner(System.in);

		for (int i = 0; i < 5; i++) {
		System.out.println("Informe um nome: ");
		a[i] = ler.nextLine();
		}

		for (int i = 0; i < 5; i++) {
		System.out.println("Nome: "+ a[i]);
		}
		}
		}
	


