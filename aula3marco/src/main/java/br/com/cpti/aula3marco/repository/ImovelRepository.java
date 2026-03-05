package br.com.cpti.aula3marco.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.cpti.aula3marco.entity.Imovel;

public interface ImovelRepository extends JpaRepository<Imovel,Long> {
    
}
