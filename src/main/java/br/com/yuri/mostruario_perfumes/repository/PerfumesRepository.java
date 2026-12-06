package br.com.yuri.mostruario_perfumes.repository;

import br.com.yuri.mostruario_perfumes.model.Perfumes;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PerfumesRepository extends JpaRepository<Perfumes, Long> {


}
