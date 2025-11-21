package br.icev.vendas;

import br.icev.vendas.excecoes.QuantidadeInvalidaException;
import br.icev.vendas.excecoes.SemEstoqueException;
import java.util.HashMap;
import java.util.Map;

public class Estoque {
    private final Map<String, Integer> quantidades;

    public Estoque() {
        this.quantidades = new HashMap<>();
    }

    public void adicionarEstoque(String codigo, int quantidade) throws QuantidadeInvalidaException {
        if (quantidade <= 0) {
            throw new QuantidadeInvalidaException("Quantidade deve ser maior que zero!");
        }
        quantidades.put(codigo, quantidades.getOrDefault(codigo, 0) + quantidade);
    }

    public int getDisponivel(String codigo) {
        return quantidades.getOrDefault(codigo, 0);
    }

    public void reservar(String codigo, int quantidade) throws SemEstoqueException {
        int disponivel = getDisponivel(codigo);
        if (disponivel < quantidade) {
            throw new SemEstoqueException("Estoque insuficiente para " + codigo);
        }
        quantidades.put(codigo, disponivel - quantidade);
    }
}