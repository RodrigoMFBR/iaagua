package com.rmf.iaagua.dto;

import com.rmf.iaagua.model.VendaId;

public record VendaRecord(
    VendaId id,
    Integer qtdeVendida,
    String nroTelefoneCliente) {
}
