package com.code_with_java.helloworld.controller;

import com.code_with_java.helloworld.model.Produto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String dizHello() {
        return "Hello World!";
    }

    @GetMapping("/produtos")
    public Produto buscaProdutos() {
        Produto p = new Produto();
        p.setId(1);
        p.setNome("Notebook");
        p.setPreco(1000.00);
        return p;
    }

    @PostMapping("/produtos")
    public Produto adicionaProdutos(@RequestBody Produto item) {
        Produto p = new Produto();
        p.setId(item.getId());
        p.setNome(item.getNome());
        p.setPreco(item.getPreco());
        return p;
    }

}
