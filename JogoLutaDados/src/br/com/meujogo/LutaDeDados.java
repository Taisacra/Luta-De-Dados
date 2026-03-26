package br.com.meujogo;

import java.util.Random;

public class LutaDeDados {

	private int jogador1Vida;
	private int jogador2Vida;
	private int dado;
	
	Random r = new Random();
	
	public LutaDeDados() {
		this.jogador1Vida = 40;
		this.jogador2Vida = 40;
	}
	
	
	public int getJogador1Vida() {
		return jogador1Vida;
	}

	public void setJogador1Vida(int jogador1Vida) {
		this.jogador1Vida = jogador1Vida;
	}

	public int getJogador2Vida() {
		return jogador2Vida;
	}

	public void setJogador2Vida(int jogador2Vida) {
		this.jogador2Vida = jogador2Vida;
	}

	public int lancarDados() {
		return this.dado = r.nextInt(6)+1;
	}
	
	public String turno(int danoJogador1, int danoJogador2) {
		int totalDano1 =  danoJogador2 + lancarDados();
		int totalDano2 =  danoJogador1 + lancarDados();
		this.jogador1Vida -= totalDano1;
		this.jogador2Vida -= totalDano2;
		
		String msg = "Jogador 1 causou " + totalDano1 + "de dano. Jogador 2 causou " + totalDano2 + "de dano.";
		
		return msg;
	}
	
	public String verificarVencedor() {
		String vencedor;
		if (this.jogador1Vida<=0 && this.jogador2Vida>0) {
			vencedor = "Jogador 2 venceu.";
		}
		else if(this.jogador2Vida <= 0 && this.jogador1Vida>0) {
			vencedor = "Jogador 1 venceu.";
		}
		else if(this.jogador2Vida == 0 && this.jogador1Vida==0) {
			vencedor = "Empate.";
		}
		else {
			vencedor = "O jogo continua.";	
		}
		return vencedor;	
	}
	
	public int cartaDano(int carta) {
		int dano = 0;
		switch(carta) {
		case 1:
			dano = 2;
			System.out.println("Sua carta possui dano igual a -2");
			break;
		case 2:
			dano = 3;
			System.out.println("Sua carta possui dano igual a -3");
			break;
		case 3:
			dano = 5;
			System.out.println("Sua carta possui dano igual a -5");
			break;
		case 4:
			System.out.println("Sua carta possui não possui dano");
			dano = 0;
			break;
		default:
			System.out.println("Carta não existe");
			break;
		}
		return dano;
	}
	

	
	public boolean jogoEmAndamento() {
			if(this.jogador1Vida>0 && this.jogador2Vida>0) {
				return true;
			}
			else return false;
	}
	
}
