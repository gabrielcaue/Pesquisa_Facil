package main.java.pesquisafacil.service;

import main.java.pesquisafacil.model.Tema;
import java.util.ArrayList;
import java.util.List;

public class TemaService {
    private final List<Tema> temas = new ArrayList<>();

    public void carregarTemas(List<Tema> lista) {
        temas.clear();
        temas.addAll(lista);
    }

    public List<Tema> getTodosTemas() {
        return temas;
    }

    public Tema buscarTemaPorNome(String nome) {
        return temas.stream()
                .filter(t -> t.getNome().equalsIgnoreCase(nome))
                .findFirst()
                .orElse(null);
    }

    public boolean cadastrarTema(String nome) {
        if (buscarTemaPorNome(nome) != null) return false;
        temas.add(new Tema(nome));
        return true;
    }
}
