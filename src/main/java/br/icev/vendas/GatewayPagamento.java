package br.icev.vendas;

import br.icev.vendas.excecoes.ErroPagamentoException;
import java.math.BigDecimal;

@FunctionalInterface
public interface GatewayPagamento {
    String cobrar(BigDecimal valor) throws ErroPagamentoException;
}