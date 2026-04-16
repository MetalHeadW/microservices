package com.metal.microservices.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.metal.microservices.service.PessoaService;
import com.metal.microservices.dto.PessoaDto;
import com.metal.microservices.entities.Pessoa;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/pessoa")
public class PessoaController {

    @Autowired
    PessoaService service;

    @PostMapping("/cadastro")
    public ResponseEntity<String> cadastro(@RequestBody Pessoa pessoa) {
        return service.cadastrar(pessoa);
    }

    @GetMapping("/todos")
    public ResponseEntity<List<PessoaDto>> listarPessoas() {
        return service.listar();
    }

    @DeleteMapping("/excluir/{id}")
    public ResponseEntity<String> excluir(@PathVariable int id) {
        return service.excluir(id);
    }

    @PutMapping("/editar/{id}")
    public ResponseEntity<String> editar(@PathVariable int id, @RequestBody Pessoa pessoa) {
        return service.editar(id, pessoa);
    }
}
