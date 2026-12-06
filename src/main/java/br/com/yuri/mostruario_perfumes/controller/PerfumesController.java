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

}
