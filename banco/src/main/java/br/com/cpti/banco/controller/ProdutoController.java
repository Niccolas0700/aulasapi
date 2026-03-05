package br.com.cpti.banco.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.cpti.banco.entity.Produto;
import br.com.cpti.banco.repository.ProdutoRepository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;




@RestController
@RequestMapping("/produtos")
public class ProdutoController {
@Autowired
private ProdutoRepository repository;

@PostMapping
public Produto inserir(@RequestBody Produto produto) {
      
    return repository.save(produto);
}
@GetMapping
public List<Produto> listar(){
return repository.findAll();
}
 @PutMapping("{id}")
    public ResponseEntity<Produto> alterar(@RequestBody Produto p, @PathVariable Long id){
        if (repository.existsById(id)) {
            p.setId(id);
            return ResponseEntity.ok(repository.save(p));
        }
        return ResponseEntity.notFound().build();
    }
 @DeleteMapping("{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

}




