package br.com.testes;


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
		assertEquals(30,lutaDeDados.getJogador1Vida());
		assertEquals(30,lutaDeDados.getJogador2Vida());		
	}
	
	@Test
	public void verificaDano() {
		lutaDeDados.turno(29, 0);
		assertEquals("Jogador 1 venceu.",lutaDeDados.verificarVencedor());		
		lutaDeDados.turno(0, 29);
		assertEquals("Jogador 2 venceu.",lutaDeDados.verificarVencedor());
	}
}
