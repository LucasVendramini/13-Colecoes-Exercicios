package Ex03;

import java.util.*;

public class Contador {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        Map<Character, Integer> contador = new HashMap<>();
        String frase;

        System.out.println("Frase --> ");
        frase = entrada.nextLine();

        for (char c : frase.toLowerCase().toCharArray()) {

            if (Character.isLetter(c)) {
                contador.put(c, contador.getOrDefault(c, 0) + 1);
            }

        }

        //Ordenar as Chaves em Uma Árvore Rubo-Negra

        Set<Character> chave = contador.keySet();
        TreeSet<Character> tree = new TreeSet<>(chave);
        tree.forEach(c -> System.out.println(c + " --> " + contador.get(c)));

    }
}
