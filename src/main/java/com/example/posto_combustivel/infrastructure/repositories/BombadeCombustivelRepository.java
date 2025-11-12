package com.example.posto_combustivel.infrastructure.repositories;

import com.example.posto_combustivel.infrastructure.entities.BombasDeCombustivel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BombadeCombustivelRepository extends JpaRepository<BombasDeCombustivel, Integer> {
}
