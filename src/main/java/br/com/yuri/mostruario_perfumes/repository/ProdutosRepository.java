package br.com.yuri.mostruario_perfumes.repository;

import br.com.yuri.mostruario_perfumes.model.Produtos;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutosRepository extends JpaRepository<Produtos, Long> {


}
