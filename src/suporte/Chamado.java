package suporte;

public class Chamado {

    private static int contador = 0;

    private int id;
    private int prioridade;
    private String descricao;
    private String solicitante;

    public Chamado(int prioridade, String descricao, String solicitante) {
        if (prioridade < 1) throw new IllegalArgumentException("Prioridade deve ser >= 1.");
        this.id = ++contador;
        this.prioridade = prioridade;
        this.descricao = descricao;
        this.solicitante = solicitante;
    }

    public int getPrioridade() { return prioridade; }
    public String getDescricao() { return descricao; }
    public String getSolicitante() { return solicitante; }
    public int getId() { return id; }

    @Override
    public String toString() {
        return "[P" + prioridade + "] #" + id + " - " + descricao + " (Solicitante: " + solicitante + ")";
    }
}
