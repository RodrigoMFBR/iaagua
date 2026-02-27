package com.rmf.iaagua.dto;

import java.math.BigDecimal;

public record ProdutoRecord(Integer codProduto,
    String nomeProduto,
    Integer qtdEmEstoque,
    BigDecimal precoUnitario) {

        public ProdutoRecord {
        if (precoUnitario != null && precoUnitario.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("O preço não pode ser negativo");
        }
    }

}
