package com.rmf.iaagua.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rmf.iaagua.model.Venda;
import com.rmf.iaagua.model.VendaId;

@Repository
public interface VendaRepository extends JpaRepository<Venda, VendaId>{

}
