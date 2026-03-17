package br.com.cpti.aula3marco.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.cpti.aula3marco.entity.Produto;

public interface ProdutoRepository extends JpaRepository<Produto,Long>{
    
}
