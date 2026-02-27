package com.rmf.iaagua.model;

import java.io.Serializable;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class VendaId implements Serializable {

    private Integer nroDaVenda;
    private Integer codigoProduto;
}