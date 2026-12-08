package br.com.yuri.mostruario_perfumes.repository;

import br.com.yuri.mostruario_perfumes.model.Categoria;
import br.com.yuri.mostruario_perfumes.model.Produtos;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProdutosRepository extends JpaRepository<Produtos, Long> {

    List<Produtos> findByCategoria(Categoria categoria);

    }

