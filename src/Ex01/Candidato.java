package Ex01;

public class Candidato {

    private double nota;
    private int anosExp;
    private String nome;

    public Candidato(double nota, int anosExp, String nome) {
        this.nota = nota;
        this.anosExp = anosExp;
        this.nome = nome;
    }

    @Override
    public String toString() {
        return String.format("Nome = %s | Nota = %.1f | Anos de Experiência = %d", nome, nota, anosExp);
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }

    public int getAnosExp() {
        return anosExp;
    }

    public void setAnosExp(int anosExp) {
        this.anosExp = anosExp;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

}
