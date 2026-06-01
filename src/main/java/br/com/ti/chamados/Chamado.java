package br.com.ti.chamados;

public class Chamado {

    private int prioridade;
    private String descricao;
    private final long sequencia; // controla ordem de criação para desempate

    private static long contador = 0;

    public Chamado(int prioridade, String descricao) {
        this.prioridade = prioridade;
        this.descricao = descricao;
        this.sequencia = contador++;
    }

    public int getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(int prioridade) {
        this.prioridade = prioridade;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public long getSequencia() {
        return sequencia;
    }

    @Override
    public String toString() {
        return String.format("Chamado{prioridade=%d, descricao='%s', ordem=%d}", prioridade, descricao, sequencia);
    }
}
