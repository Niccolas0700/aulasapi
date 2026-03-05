package br.com.cpti.aula;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/alunos")
public class AlunoController {
    private static List<Aluno> alunos = new ArrayList();

    static {
        alunos.add(new Aluno(123L, "José", "jose@gmail.com"));
        alunos.add(new Aluno(11L, "Ana", "ana@gmail.com"));
        alunos.add(new Aluno(13L, "Igor", "i@gmail.com"));
    }

    @GetMapping
    public List<Aluno> listar() {
        return alunos;
    }

    @PostMapping
    public Aluno inserir(@RequestBody Aluno aluno){
    alunos.add(aluno);
    return aluno;
        
    }


}
