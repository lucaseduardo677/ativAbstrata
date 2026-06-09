package classeAbstrata;

import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		// Nome pedido uma única vez e reutilizado nos dois jogos
		System.out.print("Digite seu nome: ");
		String nomeJogador = sc.nextLine();

		Jogo jogoTabuleiro = new JogoTabuleiro("Banco imobiliario", 3, "Quadrado", sc, nomeJogador);
		jogoTabuleiro.exibirRegras();
		jogoTabuleiro.iniciar();

		System.out.println("----------------------------------------");

		Jogo jogoCarta = new JogoCartas("Poker", 4, "Padrao", sc, nomeJogador);
		jogoCarta.exibirRegras();
		jogoCarta.iniciar();

		sc.close();
	}

}
