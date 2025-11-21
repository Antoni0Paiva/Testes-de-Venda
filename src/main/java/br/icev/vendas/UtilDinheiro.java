package br.icev.vendas;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class UtilDinheiro {

    public static BigDecimal arredondar(BigDecimal valor) {
        return valor.setScale(2, RoundingMode.HALF_UP);
    }

    public static BigDecimal garantirPositivo(BigDecimal valor) {
        if (valor.compareTo(BigDecimal.ZERO) < 0) {
            return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        }
        return valor;
    }
}