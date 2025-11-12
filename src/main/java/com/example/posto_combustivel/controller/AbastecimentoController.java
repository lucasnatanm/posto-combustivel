package com.example.posto_combustivel.controller;

import com.example.posto_combustivel.infrastructure.entities.Abastecimento;
import com.example.posto_combustivel.service.AbastecimentoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/abastecimento")
public class AbastecimentoController {

    public final AbastecimentoService abastecimentoService;

    @PostMapping
    public ResponseEntity<Void> abastecer(@RequestParam("quantidadeEmlitros") Long litros,
                                          @RequestParam("idBomba") Integer idBomba){
        abastecimentoService.abastecer(idBomba, litros);
        return ResponseEntity.accepted().build();
    }

    @GetMapping
    public ResponseEntity<List<Abastecimento>> buscarAbatecimentos() {
        return ResponseEntity.ok(abastecimentoService.buscarAbastecimento());
    }
}
