package com.metal.microservices.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.metal.microservices.converter.PessoaConverter;
import com.metal.microservices.dto.PessoaDto;
import com.metal.microservices.entities.Pessoa;
import com.metal.microservices.repository.PessoaRepository;

@Service
public class PessoaService {

    @Autowired
    PessoaRepository repository;

    @Autowired
    PessoaConverter converter;

    public ResponseEntity<String> cadastrar(Pessoa pessoa) {
        repository.save(pessoa);
        return new ResponseEntity<>("Cadastrado com sucesso", HttpStatus.OK);
    }

    public ResponseEntity<List<PessoaDto>> listar() {
        List<Pessoa> pessoas = new ArrayList<>();
        pessoas = repository.findAll();
        return new ResponseEntity<>(converter.toListDto(pessoas), HttpStatus.OK);
    }

    public ResponseEntity<String> excluir(int id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return new ResponseEntity<>("Excluído com sucesso!", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Pessoa não encontrada!", HttpStatus.NOT_FOUND);
        }
    }

    public ResponseEntity<String> editar(int id, Pessoa novaPessoa) {
        return repository.findById(id).map(pessoa -> {

            pessoa.setNome(novaPessoa.getNome());
            pessoa.setCpf(novaPessoa.getCpf());
            pessoa.setLogin(novaPessoa.getLogin());
            pessoa.setSenha(novaPessoa.getSenha());

            repository.save(pessoa);

            return new ResponseEntity<>("Atualizado com sucesso!", HttpStatus.OK);

        }).orElseGet(() -> new ResponseEntity<>("Pessoa não encontrada!", HttpStatus.NOT_FOUND));
    }
}