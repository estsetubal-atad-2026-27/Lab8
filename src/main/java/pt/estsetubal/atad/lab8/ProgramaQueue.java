package pt.estsetubal.atad.lab8;

import com.brunomnsilva.adt.queue.Queue;
import com.brunomnsilva.adt.queue.QueueLinkedList;
import com.brunomnsilva.adt.stack.Stack;
import com.brunomnsilva.adt.stack.StackArrayList;

/**
 * ATAD 2026/27 - Laboratorio 8
 *
 * Programa de demonstracao: percorrer uma fila e inverte-la com uma pilha.
 *
 * <p>NAO ALTERAR o {@code main}. Implementar apenas {@link #contem} e
 * {@link #inverter}.
 */
public class ProgramaQueue {

    public static void main(String[] args) {
        Queue<String> fila = new QueueLinkedList<>();
        fila.enqueue("A");
        fila.enqueue("B");
        fila.enqueue("C");

        System.out.println("contem B -> " + contem(fila, "B"));
        System.out.println("ordem -> " + fila);

        Queue<String> outra = new QueueLinkedList<>();
        outra.enqueue("A");
        outra.enqueue("B");
        outra.enqueue("C");

        System.out.println("contem Z -> " + contem(outra, "Z"));
        System.out.println("ordem -> " + outra);

        Queue<String> inversao = new QueueLinkedList<>();
        inversao.enqueue("A");
        inversao.enqueue("B");
        inversao.enqueue("C");

        inverter(inversao);
        System.out.println("invertida -> " + inversao);

        Queue<String> vazia = new QueueLinkedList<>();
        System.out.println("contem em vazia -> " + contem(vazia, "A"));
        System.out.println("tamanho da vazia -> " + vazia.size());

        Queue<Integer> numeros = new QueueLinkedList<>();
        numeros.enqueue(1);
        numeros.enqueue(2);
        numeros.enqueue(3);

        System.out.println("contem 2 (Integer) -> " + contem(numeros, 2));

        inverter(numeros);
        System.out.println("invertida (Integer) -> " + numeros);
    }

    /**
     * Returns whether {@code fila} contains {@code alvo}, preserving the
     * original order of the queue.
     *
     * @param fila the queue to inspect; must not be {@code null}
     * @param alvo the value to search; must not be {@code null}
     * @param <E>  the type of the elements
     * @return {@code true} if the value occurs in the queue
     * @throws IllegalArgumentException if {@code fila} or {@code alvo} is
     *                                  {@code null}
     */
    static <E> boolean contem(Queue<E> fila, E alvo) {
        // TODO: validar fila e alvo (nao nulos -> IllegalArgumentException);
        //       depois rodar a fila size() vezes (dequeue/enqueue) e comparar
        //       com equals; a ordem original tem de ficar reposta no fim.
        return false;
    }

    /**
     * Reverses the order of the elements of {@code fila}.
     *
     * @param fila the queue to reverse; must not be {@code null}
     * @param <E>  the type of the elements
     * @throws IllegalArgumentException if {@code fila} is {@code null}
     */
    static <E> void inverter(Queue<E> fila) {
        // TODO: validar fila (nao nula -> IllegalArgumentException);
        //       depois usar uma Stack<E> auxiliar (StackArrayList): esvaziar a
        //       fila para a pilha e voltar a encher a fila a partir da pilha.
    }
}
