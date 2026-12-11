package pt.estsetubal.atad.lab8;

import com.brunomnsilva.adt.map.Map;
import com.brunomnsilva.adt.map.MapHashTable;

/**
 * ATAD 2026/27 - Laboratorio 8
 *
 * Programa de demonstracao: chaves de um Map, equals/hashCode e chaves
 * mutaveis.
 *
 * <p>Corre este programa antes de implementares equals/hashCode em
 * {@link Medicamento} e volta a correr depois. NAO ALTERAR.
 */
public class ProgramaMap {

    public static void main(String[] args) {
        explorarMedicamento();
        explorarChaveMutavel();
    }

    private static void explorarMedicamento() {
        Map<Medicamento, Integer> stock = new MapHashTable<>();

        stock.put(new Medicamento("M1", "Paracetamol"), 10);

        Integer quantidade = stock.get(new Medicamento("M1", "Paracetamol"));

        System.out.println("Medicamento: " + quantidade);
    }

    private static void explorarChaveMutavel() {
        Map<MedicamentoMutavel, Integer> stock = new MapHashTable<>();

        MedicamentoMutavel m = new MedicamentoMutavel("M1", "Paracetamol");
        stock.put(m, 10);

        m.setCodigo("M2");
        Integer quantidade = stock.get(m);

        System.out.println("chave mutavel: " + quantidade);
    }
}
