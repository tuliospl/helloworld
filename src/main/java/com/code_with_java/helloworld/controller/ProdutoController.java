package com.code_with_java.helloworld.controller;

import com.code_with_java.helloworld.model.Produto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@RestController
public class ProdutoController {

    private ArrayList<Produto> database;

    public ProdutoController() {
        database = new ArrayList<>() {{
            add(new Produto(1, "Computador", 1500.0));
            add(new Produto(2, "Mouse", 50.0));
            add(new Produto(3, "Teclado", 100.0));
            add(new Produto(4, "Monitor", 500.0));
            add(new Produto(5, "Impressora", 300.0));
        }};
    }

    @GetMapping("/produtos")
    public List<Produto> buscaProdutos() {
        return database;
    }

    @GetMapping("/produtos/{id}")
    public ResponseEntity<Produto> adicionaProdutos(@PathVariable int id) {
        Produto p = database.get(id);
        if (p == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(p);
    }

    @GetMapping("/produtos/sort")
    public ResponseEntity<List<Produto>> ordenaProdutos(@RequestParam(name = "order", required = false) String order) {
        if (order == null) {
            return ResponseEntity.ok(database);
        }
        else if (order.equals("asc")) {
            return ResponseEntity.ok(database.stream().sorted(Comparator.comparing(Produto::getPreco)).toList());
        }
        else if (order.equals("desc")) {
            return ResponseEntity.ok(database.stream().sorted(Comparator.comparing(Produto::getPreco).reversed()).toList());
        }
        else {
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping("/produtos")
    public ResponseEntity<Produto> adicionaProdutos(@RequestBody Produto produto) {
        database.add(produto);
        return ResponseEntity.created(URI.create("Created")).body(produto);
    }

    @PutMapping("/produtos/{id}")
    public ResponseEntity<Produto> atualizaProduto(@PathVariable int id, @RequestBody Produto produto) {
        Produto p = database.get(id);
        p.setNome(produto.getNome());
        p.setPreco(produto.getPreco());
        if (p == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(p);
    }

    @DeleteMapping("/produtos/{id}")
    public void removeProduto(@PathVariable int id) {
        database.remove(id);
    }
}
