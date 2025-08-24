package main.java.pesquisafacil;

import main.java.pesquisafacil.controller.MenuController;
import main.java.pesquisafacil.repository.ArquivoRepository;
import main.java.pesquisafacil.service.ConteudoService;
import main.java.pesquisafacil.service.TemaService;

public class Main {
    public static void main(String[] args) {
        ArquivoRepository arquivoRepository = new ArquivoRepository();
        TemaService temaService = new TemaService();
        temaService.carregarTemas(arquivoRepository.carregarTemas());

        ConteudoService conteudoService = new ConteudoService(temaService, arquivoRepository);
        MenuController menuController = new MenuController(temaService, conteudoService);

        menuController.exemploDeUso();
    }
}
