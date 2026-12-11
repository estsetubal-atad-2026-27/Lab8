package pt.estsetubal.atad.lab8;

/**
 * ATAD 2026/27 - Laboratorio 8
 *
 * A medicine identified by its code.
 *
 * <p>TODO: implementar {@code equals} e {@code hashCode} com base no
 * {@code codigo}. O nome nao faz parte da identidade.
 */
public class Medicamento {

    private final String codigo;
    private final String nome;

    /**
     * Creates a medicine.
     *
     * @param codigo the unique code; must not be {@code null}
     * @param nome   the name; must not be {@code null}
     * @throws IllegalArgumentException if {@code codigo} or {@code nome} is
     *                                  {@code null}
     */
    public Medicamento(String codigo, String nome) {
        if (codigo == null || nome == null) {
            throw new IllegalArgumentException("codigo e nome nao podem ser null");
        }
        this.codigo = codigo;
        this.nome = nome;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    // TODO: equals e hashCode (com base no codigo)
}
