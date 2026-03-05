package br.com.cpti.aula;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/exemplos")
public class Teste {

    @GetMapping("mensagem")
    public String mensagem(){
        return "Hello World!!!";
    }

    @GetMapping("mensagem2")
    public String mensagem2(){
        return "Bem vindo a API.";
    } 
}
