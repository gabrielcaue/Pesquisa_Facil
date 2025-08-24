package main.java.pesquisafacil.model;

public class Conteudo {
    private String titulo;
    private String link;
    private String tipo;
    private String observacoes;

    public Conteudo(String titulo, String link, String tipo, String observacoes) {
        this.titulo = titulo;
        this.link = link;
        this.tipo = tipo;
        this.observacoes = observacoes;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getLink() {
        return link;
    }

    public String getTipo() {
        return tipo;
    }

    public String getObservacoes() {
        return observacoes;
    }
}
