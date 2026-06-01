package suporte;

public class FilaVaziaException extends RuntimeException {
    public FilaVaziaException() {
        super("Nao ha chamados na fila.");
    }
}
