package br.com.yuri.mostruario_perfumes.controller;

import br.com.yuri.mostruario_perfumes.model.Perfumes;
import br.com.yuri.mostruario_perfumes.repository.PerfumesRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Perfumes")
public class PerfumesController {

    private final PerfumesRepository perfumesRepository;

    public PerfumesController(PerfumesRepository perfumesRepository) {
        this.perfumesRepository = perfumesRepository;
    }

    @GetMapping
    public List<Perfumes> findAll() {
        return perfumesRepository.findAll();
    }

    @PostMapping
    public Perfumes save(@RequestBody Perfumes perfumes) {
        return perfumesRepository.save(perfumes);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Perfumes> findById(@PathVariable Long id) {
        return perfumesRepository.findById(id)
                .map(perfumes -> ResponseEntity.ok().body(perfumes))
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Perfumes> update(@PathVariable Long id, @RequestBody Perfumes p) {
        return perfumesRepository.findById(id)
                .map(perfumes -> {
                    perfumes.setNome(p.getNome());
                    perfumes.setMarca(p.getMarca());
                    perfumes.setPreco(p.getPreco());
                    perfumes.setDescricao(p.getDescricao());
                    perfumes.setDisponivel(p.isDisponivel());
                    perfumesRepository.save(perfumes);
                    return ResponseEntity.ok().body(perfumes);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!perfumesRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        perfumesRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}