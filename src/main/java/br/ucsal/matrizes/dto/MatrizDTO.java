package br.ucsal.matrizes.dto;

public class MatrizDTO {

    private Long id;
    private String curso;
    private String nomdeDaMatriz;
    private String semestre;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public String getNomdeDaMatriz() {
        return nomdeDaMatriz;
    }

    public void setNomdeDaMatriz(String nomdeDaMatriz) {
        this.nomdeDaMatriz = nomdeDaMatriz;
    }

    public String getSemestre() {
        return semestre;
    }

    public void setSemestre(String semestre) {
        this.semestre = semestre;
    }
}
