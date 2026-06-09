package classeAbstrata;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Responsável por montar, embaralhar e distribuir as cartas do baralho
public class Baralho {
    // Lista que representa o estado atual do baralho (cartas que ainda não foram distribuídas)
    private List<String> cartas = new ArrayList<>();

    // Combinações fixas que formam as 52 cartas de um baralho padrão
    private static final String[] NAIPES = {"Copas", "Ouros", "Espadas", "Paus"};
    private static final String[] VALORES = {"2","3","4","5","6","7","8","9","10","J","Q","K","A"};

    public Baralho() {
        // Gera todas as combinações de naipe x valor e embaralha na sequência
        for (String naipe : NAIPES)
            for (String valor : VALORES)
                cartas.add(valor + " de " + naipe);
        Collections.shuffle(cartas);
    }

    // Remove e retorna a carta do topo — simula a ação de "puxar uma carta"
    public String tirarCarta() {
        if (cartas.isEmpty()) return null;
        return cartas.remove(0);
    }

    // Informa quantas cartas ainda restam após a distribuição
    public int totalRestante() {
        return cartas.size();
    }
}
