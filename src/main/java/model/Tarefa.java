package main.java.model;
import java.time.LocalDate;

public class Tarefa {

    private Integer id;
    private String titulo;
    private String descricao;
    private LocalDate dataConclusao;

    // Getters e setters
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public String getDescricao() {
        return descricao;
    }
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    public LocalDate getDataConclusao() {
        return dataConclusao;
    }
    public void setDataConclusao(LocalDate dataConclusao) {
        this.dataConclusao = dataConclusao;
    }

    // Construtor
    public Tarefa(Integer id, String titulo, String descricao, LocalDate dataConclusao) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.dataConclusao = dataConclusao;
    }
    public Tarefa() {
    }

    @Override
    public String toString() {
        return "ID: " + id +
                ", Título: " + titulo +
                ", Descrição: " + descricao +
                ", Data de conclusão: " + dataConclusao;
    }
}
