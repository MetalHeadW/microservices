package com.metal.microservices.converter;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.metal.microservices.dto.PessoaDto;
import com.metal.microservices.entities.Pessoa;

@Component

public class PessoaConverter {

    public PessoaDto toDto(Pessoa pessoa) {
        return new PessoaDto(pessoa.getNome(), pessoa.getLogin());

    }

    public List<PessoaDto> toListDto(List<Pessoa> pessoas) {
        return pessoas.stream().map(pessoa -> toDto(pessoa)).collect(Collectors.toList());
    }

}
