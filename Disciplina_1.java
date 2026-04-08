package model;

public class Disciplina {

    private int idDisciplina;
    private String nomedisciplina;
    private int cargahoraria;

    public Disciplina() {}

    public Disciplina(int idDisciplina, String nomedisciplina, int cargahoraria) {
        this.idDisciplina = idDisciplina;
        this.nomedisciplina = nomedisciplina;
        this.cargahoraria = cargahoraria;
    }

    public Disciplina(String nomedisciplina, int cargahoraria) {
        this.nomedisciplina = nomedisciplina;
        this.cargahoraria = cargahoraria;
    }

    public int getIdDisciplina() {
        return idDisciplina;
    }

    public void setIdDisciplina(int idDisciplina) {
        this.idDisciplina = idDisciplina;
    }

    public String getNomedisciplina() {
        return nomedisciplina;
    }

    public void setNomedisciplina(String nomedisciplina) {
        this.nomedisciplina = nomedisciplina;
    }

    public int getCargahoraria() {
        return cargahoraria;
    }

    public void setCargahoraria(int cargahoraria) {
        this.cargahoraria = cargahoraria;
    }

    @Override
    public String toString() {
        return "Disciplina{" +
                "idDisciplina=" + idDisciplina +
                ", nomedisciplina='" + nomedisciplina + '\'' +
                ", cargahoraria=" + cargahoraria +
                '}';
    }
}
