package classeAbstrata;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Nomes {
    private static final String[] LISTA = {
        "Alice", "Bruno", "Carla", "Diego", "Elena",
        "Felipe", "Gabi", "Henrique", "Iris", "Jonas"
    };

    // Fila embaralhada que garante que cada nome só saia uma vez por rodada
    private static List<String> disponiveis = new ArrayList<>();

    // Retorna um nome único; reabastece a fila quando ela esgota
    public static String sortear() {
        if (disponiveis.isEmpty()) {
            for (String n : LISTA) disponiveis.add(n);
            Collections.shuffle(disponiveis);
        }
        return disponiveis.remove(0);
    }
}
