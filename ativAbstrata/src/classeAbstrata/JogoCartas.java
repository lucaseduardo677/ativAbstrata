package classeAbstrata;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class JogoCartas extends Jogo {
	// Limites que definem quantos jogadores a mesa comporta
	private static final int MIN_JOGADORES = 2;
	private static final int MAX_JOGADORES = 6;
	private static final int TOTAL_BARALHO = 52;

	private String tipoBaralho;
	private Scanner sc;
	// Nome do jogador humano, mantido durante toda a partida
	private String nomeJogador;

	public JogoCartas(String nome, int numeroJogadores, String tipoBaralho, Scanner sc, String nomeJogador) {
		super(nome, numeroJogadores);
		this.tipoBaralho = tipoBaralho;
		this.sc = sc;
		this.nomeJogador = nomeJogador;
	}

	@Override
	public void iniciar() {
		System.out.println("Jogo de Cartas: " + super.nome);

		// Impede que o jogo comece com um número de jogadores fora do permitido
		if (numeroJogadores < MIN_JOGADORES || numeroJogadores > MAX_JOGADORES) {
			System.out.println("Numero de jogadores invalido! Min=" + MIN_JOGADORES + " Max=" + MAX_JOGADORES);
			return;
		}

		// Jogador 0 é o humano, os demais recebem nomes aleatórios
		String[] nomes = new String[numeroJogadores];
		nomes[0] = nomeJogador;
		for (int i = 1; i < numeroJogadores; i++)
			nomes[i] = Nomes.sortear();

		// Calcula quantas cartas cada jogador recebe
		int cartasPorJogador = TOTAL_BARALHO / numeroJogadores;
		System.out.println("Jogadores: " + numeroJogadores + " Cartas por jogador: " + cartasPorJogador);

		// Cria um baralho novo já embaralhado
		Baralho baralho = new Baralho();
		Random rand = new Random();

		// Cada posição da lista externa representa a mão de um jogador
		List<List<String>> maos = new ArrayList<>();
		for (int i = 0; i < numeroJogadores; i++) maos.add(new ArrayList<>());

		// Distribui carta por carta em rodízio, como um dealer faria na vida real
		for (int i = 0; i < cartasPorJogador; i++)
			for (int j = 0; j < numeroJogadores; j++)
				maos.get(j).add(baralho.tirarCarta());

		// Exibe a mão numerada para o humano escolher qual carta jogar
		List<String> maoHumano = maos.get(0);
		System.out.println("Sua mao:");
		for (int i = 0; i < maoHumano.size(); i++)
			System.out.println((i + 1) + ". " + maoHumano.get(i));

		// Lê a escolha do jogador e valida o índice informado
		int escolha = -1;
		while (escolha < 1 || escolha > maoHumano.size()) {
			System.out.print("Escolha uma carta (1-" + maoHumano.size() + "): ");
			try {
				escolha = Integer.parseInt(sc.nextLine().trim());
			} catch (NumberFormatException e) {
				escolha = -1;
			}
		}
		String cartaHumano = maoHumano.remove(escolha - 1);
		System.out.println(nomes[0] + " jogou: " + cartaHumano);

		// CPUs jogam automaticamente sem interação
		for (int i = 1; i < numeroJogadores; i++) {
			String cartaCpu = maos.get(i).remove(rand.nextInt(maos.get(i).size()));
			System.out.println(nomes[i] + " jogou: " + cartaCpu);
		}

		// Sorteia aleatoriamente quem vence a rodada
		String vencedor = nomes[rand.nextInt(numeroJogadores)];
		System.out.println("Vencedor da rodada: " + vencedor);
	}

	@Override
	public void exibirRegras() {
		System.out.println("Cada jogador deve jogar"
				+ " uma carta por vez");
		System.out.println("Baralho: " + tipoBaralho + " Min jogadores: " + MIN_JOGADORES
				+ " Max: " + MAX_JOGADORES);
		System.out.println("Quem tiver a carta de maior valor vence a rodada");
	}

	@Override
	public String toString() {
		return super.toString()
				+ " Tipo baralho: " + tipoBaralho;
	}
}
