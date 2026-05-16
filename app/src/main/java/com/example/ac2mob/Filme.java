package com.example.ac2mob;

public class Filme {

    private String nome;
    private String tipo;
    private String genero;
    private String ano;
    private String nota;
    private boolean assistido;

    public Filme() {
    }

    public Filme(String nome, String tipo, String genero,
                 String ano, String nota, boolean assistido) {

        this.nome = nome;
        this.tipo = tipo;
        this.genero = genero;
        this.ano = ano;
        this.nota = nota;
        this.assistido = assistido;
    }

    public String getNome() {
        return nome;
    }

    public String getTipo() {
        return tipo;
    }

    public String getGenero() {
        return genero;
    }

    public String getAno() {
        return ano;
    }

    public String getNota() {
        return nota;
    }

    public boolean isAssistido() {
        return assistido;
    }
}