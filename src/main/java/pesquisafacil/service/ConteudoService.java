package main.java.pesquisafacil.service;

import main.java.pesquisafacil.service.TemaService;
import main.java.pesquisafacil.model.Conteudo;
import main.java.pesquisafacil.model.Tema;
import main.java.pesquisafacil.repository.ArquivoRepository;

public class ConteudoService {
    private final TemaService temaService;
    private final ArquivoRepository arquivoRepository;

    public ConteudoService(TemaService temaService, ArquivoRepository arquivoRepository) {
        this.temaService = temaService;
        this.arquivoRepository = arquivoRepository;
    }

    public String cadastrarConteudo(String temaNome, String titulo, String link, String tipo, String observacoes) {
        if (titulo == null || titulo.isBlank()) return "Título inválido.";
        if (link == null || !link.startsWith("http")) return "Link inválido.";
        if (tipo == null || tipo.isBlank()) return "Tipo inválido.";

        Tema tema = temaService.buscarTemaPorNome(temaNome);
        if (tema == null) return "Tema não encontrado.";

        Conteudo conteudo = new Conteudo(titulo, link, tipo, observacoes);
        tema.adicionarConteudo(conteudo);
        arquivoRepository.salvarTemas(temaService.getTodosTemas());

        return "Conteúdo cadastrado com sucesso.";
    }
}
