package br.com.cpti.aula3marco.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.cpti.aula3marco.entity.Proprietario;

public interface ProprietarioRepository extends JpaRepository<Proprietario,Long> {
    
}
