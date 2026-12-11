package pt.estsetubal.atad.lab8;

import com.brunomnsilva.adt.stack.Stack;
import com.brunomnsilva.adt.stack.StackArrayList;

/**
 * ATAD 2026/27 - Laboratorio 8
 *
 * Programa de demonstracao: parenteses balanceados com uma pilha.
 *
 * <p>NAO ALTERAR o {@code main}. Implementar apenas
 * {@link #estaBalanceado(String)}.
 */
public class ProgramaStack {

    public static void main(String[] args) {
        System.out.println("vazio -> " + estaBalanceado(""));
        System.out.println("() -> " + estaBalanceado("()"));
        System.out.println("()[]{} -> " + estaBalanceado("()[]{}"));
        System.out.println("({[]}) -> " + estaBalanceado("({[]})"));
        System.out.println("a(b[c]{d})e -> " + estaBalanceado("a(b[c]{d})e"));
        System.out.println("( -> " + estaBalanceado("("));
        System.out.println(") -> " + estaBalanceado(")"));
        System.out.println("([)] -> " + estaBalanceado("([)]"));
    }

    /**
     * Returns whether the brackets in {@code texto} are balanced.
     *
     * <p>Only the characters '(', ')', '[', ']', '{' and '}' are considered;
     * all other characters are ignored. Each closing bracket must match the
     * most recent unmatched opening bracket.
     *
     * @param texto the text to check; must not be {@code null}
     * @return {@code true} if the brackets are balanced
     * @throws IllegalArgumentException if {@code texto} is {@code null}
     */
    static boolean estaBalanceado(String texto) {
        // TODO: validar texto (nao nulo -> IllegalArgumentException); depois
        //       criar uma Stack<Character> (StackArrayList) e percorrer o texto
        //       com charAt(i): abertura -> push; fecho -> pop e verificar o par;
        //       no fim, a pilha tem de estar vazia.
        return false;
    }
}
