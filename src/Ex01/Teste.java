package Ex01;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Teste {
    public static void main(String[] args) {

        List<Candidato> lista = new ArrayList<>();

        lista.add(new Candidato(10, 20, "Lucas Vendramini"));
        lista.add(new Candidato(8.5, 5, "Enzo Cezar"));
        lista.add(new Candidato(9.7, 8, "Gabriel Jose"));
        lista.add(new Candidato(10, 14, "Rebeca Berbert"));
        lista.add(new Candidato(8.3, 20, "Julia Mendes"));

        //Critério de Ordenação
        Comparator<Candidato> criterio = Comparator.comparing(Candidato::getNota)
                .thenComparing(Candidato::getAnosExp).reversed()
                .thenComparing(Candidato::getNome);

        //Aplicar Critério de Ordenação
        lista.sort(criterio);

        //Lista de Candidatos Após Aplicar Critério de Ordenação
        lista.forEach(candidato -> System.out.println(candidato));

    }
}