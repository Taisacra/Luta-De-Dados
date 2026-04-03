package br.com.meujogo;

import java.util.Random;

public class LutaDeDados {

	private int jogador1Vida;
	private int jogador2Vida;
	private int dado;
	private int danoBase;
	
	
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

	protected int lancarDados() {
		return this.dado = r.nextInt(6)+1;
	}
	
	public int sortearDano() {
		return this.danoBase = r.nextInt(2)+2;
	}
	
	public String turno(int danoJogador1, int danoJogador2) {
		String msg;		
		int totalDano1 =  danoJogador2 + lancarDados();
		int totalDano2 =  danoJogador1 + lancarDados();
		this.jogador1Vida -= totalDano1;
		
		if(this.jogador1Vida <=0) {
			msg = "";
			return msg;
		}
		
		this.jogador2Vida -= totalDano2;
		
		msg = "Jogador 1 causou " + totalDano1 + " de dano. Jogador 2 causou " + totalDano2 + " de dano.";
		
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
		else if(this.jogador2Vida <= 0 && this.jogador1Vida <= 0) {
			vencedor = "Empate.";
		}
		else {
			vencedor = "O jogo continua.";	
		}
		return vencedor;	
	}
	
	
	public boolean jogoEmAndamento() {
			if(this.jogador1Vida>0 && this.jogador2Vida>0) {
				return true;
			}
			else return false;
	}
	
}
