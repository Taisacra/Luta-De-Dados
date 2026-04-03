package br.com.testes;


import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import br.com.meujogo.LutaDeDados;


public class LutaDeDadosTest {
	
	private LutaDeDados lutaDeDados;
	
	@BeforeEach
	public void setup() {
		lutaDeDados = new LutaDeDados(); 
		
	}
	
	@Test
	public void inicializacao() {
		lutaDeDados.setJogador2Vida(40);
		lutaDeDados.setJogador1Vida(40);
		assertEquals(40,lutaDeDados.getJogador1Vida());
		assertEquals(40,lutaDeDados.getJogador2Vida());		
	}
	
	@Test
	public void verificaDano() {
		lutaDeDados.setJogador2Vida(40);
		lutaDeDados.setJogador1Vida(40);
		lutaDeDados.turno(lutaDeDados.getJogador2Vida(), 0);
		assertEquals("Jogador 1 venceu.",lutaDeDados.verificarVencedor());	
		lutaDeDados.setJogador2Vida(40);
		lutaDeDados.setJogador1Vida(40);
		lutaDeDados.turno(0, lutaDeDados.getJogador1Vida());
		assertEquals("Jogador 2 venceu.",lutaDeDados.verificarVencedor());
	}
	
	@Test
	public void  testeDeVitoriaJogador1() {
		lutaDeDados.setJogador2Vida(0);
		lutaDeDados.setJogador1Vida(10);
		assertEquals("Jogador 1 venceu.", lutaDeDados.verificarVencedor());
		assertFalse(lutaDeDados.jogoEmAndamento());	
	}
	
	@Test
	public void  testeDeDerrotaJogador2() {
		lutaDeDados.setJogador2Vida(10);
		lutaDeDados.setJogador1Vida(0);
		assertEquals("Jogador 2 venceu.", lutaDeDados.verificarVencedor());
		assertFalse(lutaDeDados.jogoEmAndamento());
	}
	
	
	@Test
	public void  testeDeEmpatea() {
		lutaDeDados.setJogador2Vida(0);
		lutaDeDados.setJogador1Vida(0);
		assertEquals("Empate.", lutaDeDados.verificarVencedor());
	}
	
	@Test
	public void  testeDeJogoAndamento() {
		lutaDeDados.setJogador2Vida(15);
		lutaDeDados.setJogador1Vida(20);
		assertEquals("O jogo continua.", lutaDeDados.verificarVencedor());
		assertTrue(lutaDeDados.jogoEmAndamento());
	}
	
	@Test
	public void  testeLancarDados() {
		lutaDeDados.setJogador1Vida(30);
		lutaDeDados.turno(0, 0);
		assertTrue(lutaDeDados.getJogador1Vida() >= 24 && lutaDeDados.getJogador1Vida() <=29);
		System.out.println("Com dano base 0, o total deve estar entre 24 e 29. \nResultado " + lutaDeDados.getJogador1Vida());
	}
	
}
