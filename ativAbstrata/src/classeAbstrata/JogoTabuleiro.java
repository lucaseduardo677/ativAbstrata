package classeAbstrata;

import java.util.Random;
import java.util.Scanner;

public class JogoTabuleiro extends Jogo {
	// Número da casa que um jogador precisa alcançar para vencer
	private static final int META = 30;

	private String tipoTabuleiro;
	private Scanner sc;
	// Nome do jogador humano, mantido durante toda a partida
	private String nomeJogador;

	public JogoTabuleiro(String nome, int numeroJogadores, String tipoTabuleiro, Scanner sc, String nomeJogador) {
		super(nome, numeroJogadores);
		this.tipoTabuleiro = tipoTabuleiro;
		this.sc = sc;
		this.nomeJogador = nomeJogador;
	}

	@Override
	public void iniciar() {
		System.out.println("Jogo de tabuleiro: " + super.nome);
		System.out.println("Tabuleiro: " + tipoTabuleiro + " Meta: casa " + META);

		// Jogador 0 é o humano, os demais recebem nomes aleatórios
		String[] nomes = new String[numeroJogadores];
		nomes[0] = nomeJogador;
		for (int i = 1; i < numeroJogadores; i++)
			nomes[i] = Nomes.sortear();

		// Arrays paralelos que guardam a posição atual de cada jogador
		int[] posicoes = new int[numeroJogadores];

		Random rand = new Random();
		int rodadas = 0;
		// Controla o fluxo do jogo — enquanto ninguém venceu, o loop continua
		String vencedor = null;

		while (vencedor == null) {
			rodadas++;
			System.out.println("Rodada " + rodadas);

			for (int i = 0; i < numeroJogadores; i++) {
				int dado;

				if (i == 0) {
					// Humano pressiona Enter para lançar o dado
					System.out.print(nomeJogador + " pressione Enter para lancar o dado: ");
					sc.nextLine();
					dado = rand.nextInt(6) + 1;
				} else {
					// CPU lança automaticamente sem interação
					dado = rand.nextInt(6) + 1;
				}

				posicoes[i] += dado;
				System.out.println(nomes[i] + " tirou " + dado + " casa " + posicoes[i]);

				// Assim que alguém alcança a meta, o jogo encerra imediatamente
				if (posicoes[i] >= META) {
					vencedor = nomes[i];
					break;
				}
			}
			// Separador visual entre rodadas, exceto na rodada final
			if (vencedor == null) System.out.println("-");
		}

		System.out.println("Vencedor: " + vencedor + " chegou a casa " + META);
		System.out.println("Total de rodadas: " + rodadas);

		// Exibe onde cada jogador parou ao fim da partida
		System.out.println("Posicoes finais:");
		for (int i = 0; i < numeroJogadores; i++)
			System.out.println(nomes[i] + " casa " + posicoes[i]);
	}

	@Override
	public void exibirRegras() {
	}

	@Override
	public String toString() {
		return super.toString() + " Tipo tabuleiro: " + tipoTabuleiro;
	}
}
