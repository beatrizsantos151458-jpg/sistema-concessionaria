package com.concessionaria.sistema.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.concessionaria.sistema.entity.Veiculo;

public interface VeiculoRepository extends JpaRepository<Veiculo, Long> {

    List<Veiculo> findByMarcaContainingIgnoreCase(String marca);

}