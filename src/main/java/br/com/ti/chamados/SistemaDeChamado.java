package br.com.ti.chamados;

public class SistemaDeChamado {

    private Node cabeca;
    private long tamanho;

    public SistemaDeChamado() {
        this.cabeca = null;
        this.tamanho = 0;
    }

    public void adicionar(Chamado chamado) {
        Node novo = new Node(chamado);
        tamanho++;

        // Lista vazia ou novo chamado tem prioridade maior que o primeiro
        if (cabeca == null || deveVirAntes(chamado, cabeca.chamado)) {
            novo.proximo = cabeca;
            cabeca = novo;
            return;
        }

        // Percorre a lista para encontrar a posição correta de inserção
        Node atual = cabeca;
        while (atual.proximo != null && !deveVirAntes(chamado, atual.proximo.chamado)) {
            atual = atual.proximo;
        }

        novo.proximo = atual.proximo;
        atual.proximo = novo;
    }

    public Chamado proximo() {
        if (cabeca == null) {
            return null;
        }
        Chamado chamado = cabeca.chamado;
        cabeca = cabeca.proximo;
        tamanho--;
        return chamado;
    }

    public Chamado consultarOProximo() {
        if (cabeca == null) {
            return null;
        }
        return cabeca.chamado;
    }

    public long tamanho() {
        return tamanho;
    }

    private boolean deveVirAntes(Chamado candidato, Chamado atual) {
        if (candidato.getPrioridade() != atual.getPrioridade()) {
            return candidato.getPrioridade() > atual.getPrioridade();
        }
        return candidato.getSequencia() < atual.getSequencia();
    }

    @Override
    public String toString() {
        if (cabeca == null) {
            return "  (fila vazia)";
        }

        // Coleta todos os chamados para calcular largura dinâmica da coluna descrição
        java.util.List<Chamado> lista = new java.util.ArrayList<>();
        Node atual = cabeca;
        while (atual != null) {
            lista.add(atual.chamado);
            atual = atual.proximo;
        }

        int maxDesc = "Descrição".length();
        for (Chamado c : lista) {
            maxDesc = Math.max(maxDesc, c.getDescricao().length());
        }
        maxDesc = Math.min(maxDesc, 40); // limita em 40 chars

        String sep = "  +" + "-".repeat(4) + "+" + "-".repeat(maxDesc + 2) + "+" + "-".repeat(12) + "+" + "-".repeat(8) + "+";
        String fmt = "  | %-2s | %-" + maxDesc + "s | %-10s | %-6s |%n";

        StringBuilder sb = new StringBuilder();
        sb.append(sep).append("\n");
        sb.append(String.format(fmt, "#", "Descrição", "Prioridade", "Ordem"));
        sb.append(sep).append("\n");

        for (int i = 0; i < lista.size(); i++) {
            Chamado c = lista.get(i);
            String desc = c.getDescricao().length() > maxDesc
                    ? c.getDescricao().substring(0, maxDesc - 1) + "…"
                    : c.getDescricao();
            String prioLabel = prioLabel(c.getPrioridade());
            sb.append(String.format(fmt, i + 1, desc, prioLabel, c.getSequencia()));
        }

        sb.append(sep);
        sb.append(String.format("%n  Total: %d chamado(s)  |  próximo a ser atendido: #1", tamanho));
        return sb.toString();
    }

    private String prioLabel(int p) {
        String nivel;
        if      (p >= 9) nivel = "CRITICA";
        else if (p >= 7) nivel = "ALTA";
        else if (p >= 4) nivel = "MEDIA";
        else if (p >= 2) nivel = "BAIXA";
        else             nivel = "MINIMA";
        return p + " (" + nivel + ")";
    }
}
