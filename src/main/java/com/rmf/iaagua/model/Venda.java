package com.rmf.iaagua.model;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "venda")
@Data
public class Venda {

    @EmbeddedId
    private VendaId id;

    private Integer qtdeVendida;
    
    private String nroTelefoneCliente;
}