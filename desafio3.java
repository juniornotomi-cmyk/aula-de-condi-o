package exemplos;
import java.until.Scanner;
public class desafio3 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

int notas = 0;
int questao = 10;
int alternativas = 5;
		
System.out.println("Escolha um número 1-a, 2-b, 3-c, 4-d, 5-e");

while (alternativas != notas) {
	System.out.println("Informe a resposta");
	ler.nextInt();
	notas ++;
	
	switch (questao) {
	case 1:
		System.out.println("Resposta certa é a");
	case 2:
		System.out.println("Resposta certa é b");
	case 3:
		System.out.println("Resposta certa é c");
	case 4:
		System.out.println("Resposta certa é d");
	case 5:
		System.out.println("Resposta certa é e");
		
		default:
			System.out.println("A reposta certa");
	}
}
ler.close();
	}
}
