package main.java.pesquisafacil.repository;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import main.java.pesquisafacil.model.Tema;

import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class ArquivoRepository {
    private static final String CAMINHO_ARQUIVO = "dados.json";
    private final Gson gson = new Gson();

    public void salvarTemas(List<Tema> temas) {
        try (Writer writer = new FileWriter(CAMINHO_ARQUIVO)) {
            gson.toJson(temas, writer);
        } catch (IOException e) {
            System.out.println("Erro ao salvar dados: " + e.getMessage());
        }
    }

    public List<Tema> carregarTemas() {
        try (Reader reader = new FileReader(CAMINHO_ARQUIVO)) {
            Type tipoLista = new TypeToken<List<Tema>>() {}.getType();
            return gson.fromJson(reader, tipoLista);
        } catch (IOException e) {
            return new ArrayList<>();
        }
    }
}
