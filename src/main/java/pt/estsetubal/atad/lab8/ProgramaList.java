package pt.estsetubal.atad.lab8;

import com.brunomnsilva.adt.list.List;
import com.brunomnsilva.adt.list.ListArrayList;

/**
 * ATAD 2026/27 - Laboratorio 8
 *
 * Programa de demonstracao: remover todas as ocorrencias de um valor numa
 * lista, percorrendo-a por indice (a List nao tem iterador).
 *
 * <p>NAO ALTERAR o {@code main}. Implementar apenas
 * {@link #removerTodos}.
 */
public class ProgramaList {

    public static void main(String[] args) {
        List<String> lista = new ListArrayList<>();
        lista.add("A");
        lista.add("B");
        lista.add("A");
        lista.add("A");

        System.out.println("antes -> " + lista);
        removerTodos(lista, "A");
        System.out.println("depois -> " + lista);

        List<String> repetida = new ListArrayList<>();
        repetida.add("A");
        repetida.add("A");
        repetida.add("A");

        System.out.println("antes -> " + repetida);
        removerTodos(repetida, "A");
        System.out.println("depois -> " + repetida);

        List<String> semAlvo = new ListArrayList<>();
        semAlvo.add("A");
        semAlvo.add("B");
        semAlvo.add("C");

        System.out.println("antes -> " + semAlvo);
        removerTodos(semAlvo, "Z");
        System.out.println("depois -> " + semAlvo);
    }

    /**
     * Removes every occurrence of {@code alvo} from {@code lista}, preserving
     * the relative order of the remaining elements.
     *
     * <p>The list has no iterator and no {@code contains}: traverse it with
     * {@code get}/{@code size} and compare with {@code equals}.
     *
     * @param lista the list to modify; must not be {@code null}
     * @param alvo  the value to remove; must not be {@code null}
     * @param <E>   the type of the elements
     * @throws IllegalArgumentException if {@code lista} or {@code alvo} is
     *                                  {@code null}
     */
    static <E> void removerTodos(List<E> lista, E alvo) {
        // TODO: validar lista e alvo (nao nulos -> IllegalArgumentException);
        //       depois tenta a abordagem do inicio para o fim e observa o
        //       resultado; por fim a de tras para a frente. A alinea b) do
        //       enunciado pergunta porque e que a primeira falha.
    }
}
