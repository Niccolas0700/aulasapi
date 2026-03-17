package br.com.cpti.aula3marco.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.cpti.aula3marco.entity.Produto;
import br.com.cpti.aula3marco.repository.ProdutoRepository;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {
@Autowired
private ProdutoRepository repository;

@PostMapping
public Produto inserir(@Valid @RequestBody Produto p){
    return repository.save(p);
}

}
