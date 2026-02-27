package com.rmf.iaagua.model;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Produto {
    @Id
    private Integer codProduto;
    private String nomeProduto;
    private Integer qtdEmEstoque;
    private BigDecimal precoUnitario;

}
