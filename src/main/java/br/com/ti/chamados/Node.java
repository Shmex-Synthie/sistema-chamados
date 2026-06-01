package br.com.ti.chamados;

/**
 * Nó interno usado pela lista encadeada do SistemaDeChamado.
 */
class Node {
    Chamado chamado;
    Node proximo;

    Node(Chamado chamado) {
        this.chamado = chamado;
        this.proximo = null;
    }
}
