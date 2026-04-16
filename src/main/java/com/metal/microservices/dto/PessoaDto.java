package com.metal.microservices.dto;

public class PessoaDto {
    String nome;
    String login;

    public PessoaDto(String nome, String login) {
        this.nome = nome;
        this.login = login;

    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getNome() {
        return nome;
    }

    public String getLogin() {
        return login;
    }
}
