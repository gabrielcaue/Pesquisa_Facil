package main.java.pesquisafacil.model;

import main.java.pesquisafacil.model.Conteudo;

import java.util.ArrayList;
import java.util.List;

public class Tema {
    private String nome;
    private List<Conteudo> conteudos = new ArrayList<>();

    public Tema(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public List<Conteudo> getConteudos() {
        return conteudos;
    }

    public void adicionarConteudo(Conteudo conteudo) {
        conteudos.add(conteudo);
    }
}
