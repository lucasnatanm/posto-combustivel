package com.example.posto_combustivel.service;

import com.example.posto_combustivel.infrastructure.entities.BombasDeCombustivel;
import com.example.posto_combustivel.infrastructure.repositories.BombadeCombustivelRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BombaDeCombustivelService {

    private final BombadeCombustivelRepository bombadeCombustivelRepository;

    public void criar(BombasDeCombustivel bombasDeCombustivel){
        bombadeCombustivelRepository.save(bombasDeCombustivel);
    }

    public BombasDeCombustivel buscarBombaCombustivelPorId(Integer id){
        return bombadeCombustivelRepository.findById(id).orElseThrow(() ->
                new NullPointerException("Bomba de combustivel não encontrada pelo id" + id));
    }

    public List<BombasDeCombustivel> buscarBombaDeCombustivel() {
        return bombadeCombustivelRepository.findAll();
    }

    @Transactional
    public void deletarBombaCombustivel(Integer id){
        bombadeCombustivelRepository.deleteById(id);
    }

    public void alterarBombaDeCombustivel(Integer id, BombasDeCombustivel bombasDeCombustivel){
        BombasDeCombustivel bomba = buscarBombaCombustivelPorId(id);
        bombasDeCombustivel.setId(bomba.getId());
        bombadeCombustivelRepository.save(bombasDeCombustivel);
    }
}
