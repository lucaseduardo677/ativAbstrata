package classeAbstrata;

// Classe abstrata que define o contrato comum a todos os tipos de jogo
public abstract class Jogo {
    // Dados básicos que qualquer jogo precisa ter
    String nome;
    int numeroJogadores;

    public Jogo(String nome, int numeroJogadores) {
        this.nome = nome;
        this.numeroJogadores = numeroJogadores;
    }

    // Cada subclasse implementa sua própria lógica de início e regras
    public abstract void iniciar();
    public abstract void exibirRegras();

    // Representação textual padrão, pode ser sobrescrita pelas subclasses
    public String toString() {
        return "Nome: " + nome + " | Jogadores: " + numeroJogadores;
    }
}
