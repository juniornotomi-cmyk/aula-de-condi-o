package exemplos;

import java.util.Scanner;
public class desafios060526 {

	public static void main(String[] args) {
		
		Scanner ler = new Scanner(System.in);
			System.out.println("Digite um número: "); 
			ler.nextInt();
			
		int tentativas = 0;
	        int chute = 0;
	        System.out.println("tente adivinhar um número entre 1 a 100");

	        int numeroSecreto = 0;
			while (chute != numeroSecreto) {
	            System.out.print("Seu chute: ");
	        
				Scanner scanner = null;
				chute = scanner.nextInt();
	            tentativas++;
	            ler.close();
	            if (chute == numeroSecreto) {
	                System.out.println("Parabéns! Você acertou em " + tentativas + " tentativas.");
	            } else if (chute < numeroSecreto) {
	                System.out.println("O número secreto é maior.");
	            } else {
	                System.out.println("O número secreto é menor.");
	            
	}
	}
}
	}