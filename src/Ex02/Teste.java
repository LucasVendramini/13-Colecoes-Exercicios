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

        //Lista de Todos os Alunos Matriculados

        System.out.println("----------Lista de Todos os Alunos Matriculados----------");

        Set<Aluno> uniao = new HashSet<>(turmaBD);

        uniao.addAll(turmaED);
        uniao.forEach(aluno -> System.out.println(aluno));

        //Listagem de Todos os Alunos que Fazem as Duas Disciplinas

        System.out.println("----------Lista dos Alunos Matriculados em BD e ED----------");

        Set<Aluno> nasDuas = new HashSet<>(turmaBD);

        nasDuas.retainAll(turmaED);
        nasDuas.forEach(aluno -> System.out.println(aluno));

        //Listagem dos Alunos Matriculados Apenas em Banco de Dados

        System.out.println("----------Lista dos Alunos Matriculados Apenas em BD----------");

        Set<Aluno> emBD = new HashSet<>(turmaBD);

        emBD.removeAll(turmaED);
        emBD.forEach(aluno -> System.out.println(aluno));

    }
}
