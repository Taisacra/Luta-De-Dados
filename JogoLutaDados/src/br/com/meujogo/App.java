package br.com.meujogo;

import java.util.Scanner;

public class App {
	
	public static void main(String[] args) {
		
		LutaDeDados lutaDeDados = new LutaDeDados();
		Scanner sc = new Scanner(System.in);
		String andamento = lutaDeDados.verificarVencedor();
		
		while(andamento == "O jogo continua."){
			System.out.println("Jogador número 1, escolha uma carta de 1 a 4:");
			int carta1 = sc.nextInt();
			int dano1 = lutaDeDados.cartaDano(carta1);
		
			System.out.println("Jogador número 2, escolha uma carta de 1 a 4:");
			int carta2 = sc.nextInt();
			int dano2 = lutaDeDados.cartaDano(carta2);
			
			lutaDeDados.turno(dano1, dano2);
		}
					
	}
	
}
