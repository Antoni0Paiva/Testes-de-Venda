package br.icev.vendas;

import br.icev.vendas.excecoes.QuantidadeInvalidaException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.Map;

public class Carrinho {
    private final Map<String, ItemCarrinho> itens;

    public Carrinho() {
        this.itens = new HashMap<>();
    }

    public void adicionar(Produto produto, int quantidade) throws QuantidadeInvalidaException {
        if (quantidade <= 0) {
            throw new QuantidadeInvalidaException("Quantidade deve ser maior que zero!");
        }

        String codigo = produto.getCodigo();
        if (itens.containsKey(codigo)) {
            ItemCarrinho item = itens.get(codigo);
            itens.put(codigo, new ItemCarrinho(produto, item.quantidade + quantidade));
        } else {
            itens.put(codigo, new ItemCarrinho(produto, quantidade));
        }
    }

    public BigDecimal getSubtotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (ItemCarrinho item : itens.values()) {
            BigDecimal valorItem = item.produto.getPrecoUnitario()
                    .multiply(new BigDecimal(item.quantidade))
                    .setScale(2, RoundingMode.HALF_UP);
            total = total.add(valorItem);
        }
        return total;
    }

    public int getTotalItens() {
        return itens.values().stream()
                .mapToInt(item -> item.quantidade)
                .sum();
    }

    public BigDecimal getTotalCom(PoliticaDesconto politica) {
        BigDecimal subtotal = getSubtotal();
        BigDecimal totalComDesconto = politica.aplicar(subtotal);

        if (totalComDesconto.compareTo(BigDecimal.ZERO) < 0) {
            return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        }

        return totalComDesconto.setScale(2, RoundingMode.HALF_UP);
    }

    private static class ItemCarrinho {
        final Produto produto;
        final int quantidade;

        ItemCarrinho(Produto produto, int quantidade) {
            this.produto = produto;
            this.quantidade = quantidade;
        }
    }
}