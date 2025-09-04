package Ex02;

import java.util.HashSet;
import java.util.Set;

public class Teste {
    public static void main(String[] args) {

        Set<Aluno> turmaBD = new HashSet<>();

        turmaBD.add(new Aluno(10, "A", "SI"));
        turmaBD.add(new Aluno(20, "B", "ADM"));
        turmaBD.add(new Aluno(10, "C", "Engenharia"));

        Set<Aluno> turmaED = new HashSet<>();
        turmaED.add(new Aluno(20, "B", "ADM"));
        turmaED.add(new Aluno(30, "D", "ADS"));

        turmaBD.forEach(aluno -> System.out.println(aluno));

    }
}
