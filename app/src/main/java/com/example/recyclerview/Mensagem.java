package com.example.recyclerview;

public class Mensagem {

    private String nome;
    private String mensagem;
    private String horario;

    public Mensagem (String nome, String mensagem, String horario){
        this.nome = nome;
        this.mensagem = mensagem;
        this.horario = horario;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getMensagem() {
        return mensagem;
    }

    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }
}
