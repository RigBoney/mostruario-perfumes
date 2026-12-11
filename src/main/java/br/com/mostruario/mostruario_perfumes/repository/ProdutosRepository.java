package br.com.mostruario.mostruario_perfumes.repository;

import br.com.mostruario.mostruario_perfumes.model.enums.Categoria;
import br.com.mostruario.mostruario_perfumes.model.Produtos;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProdutosRepository extends JpaRepository<Produtos, Long> {

    List<Produtos> findByCategoria(Categoria categoria);

    List<Produtos> findByNomeContainingIgnoreCase(String nome);

    List<Produtos> findByCategoriaAndNomeContainingIgnoreCase(Categoria categoria, String nome);

    }

