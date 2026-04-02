package br.com.meujogo;


public class App {
	
	public static void main(String[] args) {
		
		int cont = 0;
		LutaDeDados lutaDeDados = new LutaDeDados();
		
		do{
			cont++;
			System.out.println("Turno: " + cont);
			System.out.println("Sorteando o dano do jogador 1...");
			int dano1= lutaDeDados.sortearDano();
			System.out.println("Jogador 1, seu dano nesse turno é: " + dano1);
		
			System.out.println("Sorteando o dano do jogador 2...");
			int dano2 = lutaDeDados.sortearDano();
			System.out.println("Jogador 2, seu dano nesse turno é: " + dano2);
					
			System.out.println(lutaDeDados.turno(dano1, dano2));
			
			System.out.println("Final do turno:"
					+ " Vida jogador 1 = " + lutaDeDados.getJogador1Vida()
					+ " \nVida jogador 2 =  " + lutaDeDados.getJogador2Vida());
			
			System.out.println(lutaDeDados.verificarVencedor() + "\n" );
			
		}while(lutaDeDados.jogoEmAndamento());
		
		
					
	}
	
}
