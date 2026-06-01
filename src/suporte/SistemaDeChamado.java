package suporte;

public class SistemaDeChamado {

    private No inicio;
    private long quantidade;

    private static class No {
        Chamado chamado;
        No seguinte;

        No(Chamado chamado) {
            this.chamado = chamado;
            this.seguinte = null;
        }
    }

    public boolean isEmpty() {
        return quantidade == 0;
    }

    public void adicionar(Chamado chamado) {
        if (chamado == null) throw new IllegalArgumentException("Chamado invalido.");

        No novoNo = new No(chamado);

        if (isEmpty() || chamado.getPrioridade() < inicio.chamado.getPrioridade()) {
            novoNo.seguinte = inicio;
            inicio = novoNo;
        } else {
            No atual = inicio;
            while (atual.seguinte != null
                    && atual.seguinte.chamado.getPrioridade() <= chamado.getPrioridade()) {
                atual = atual.seguinte;
            }
            novoNo.seguinte = atual.seguinte;
            atual.seguinte = novoNo;
        }

        quantidade++;
    }

    public Chamado proximo() {
        if (isEmpty()) throw new FilaVaziaException();
        Chamado removido = inicio.chamado;
        inicio = inicio.seguinte;
        quantidade--;
        return removido;
    }

    public Chamado consultarOProximo() {
        if (isEmpty()) throw new FilaVaziaException();
        return inicio.chamado;
    }

    public long tamanho() {
        return quantidade;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Chamados na fila:\n");
        No atual = inicio;
        int pos = 1;
        while (atual != null) {
            sb.append("  ").append(pos++).append(". ").append(atual.chamado).append("\n");
            atual = atual.seguinte;
        }
        return sb.toString();
    }
}
