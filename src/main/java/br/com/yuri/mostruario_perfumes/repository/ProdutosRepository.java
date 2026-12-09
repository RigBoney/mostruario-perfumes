package br.com.yuri.mostruario_perfumes.repository;

import br.com.yuri.mostruario_perfumes.model.Categoria;
import br.com.yuri.mostruario_perfumes.model.Produtos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.parser.Part;

import java.util.List;

public interface ProdutosRepository extends JpaRepository<Produtos, Long> {

    List<Produtos> findByCategoria(Categoria categoria);

    List<Produtos> findByNomeContainingIgnoreCase(String nome);

    List<Produtos> findByCategoriaAndNomeContainingIgnoreCase(Categoria categoria, String nome);

    }

