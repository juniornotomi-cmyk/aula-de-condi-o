package exemplos;

import java.until.Random;
import java.until.Scanner;

public class desafio2 {
	
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		Random ale = new Random();
		
		int numero = 0;
		int tesouro = 0;
		int dragao;
		
		dragao = ale.nextInt(3) + 1;
		
		while (numero != dragao) {
			System.out.println("vá para esquerda(1)-direita(2)- frente(3)");
			numero = ler.nextInt();
			System.out.println("Encontrou o tesouro");
			
			tesouro ++;
		}
		
		System.out.println("Você perdeu ! encontrou o dragão");
		System.out.println("Sua pontuação: " + tesouro);
		ler.close();
		
	}
}