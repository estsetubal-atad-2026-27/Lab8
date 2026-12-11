package pt.estsetubal.atad.lab8;

/**
 * ATAD 2026/27 - Laboratorio 8
 *
 * A medicine whose code can change after the object is created. Used to
 * observe what happens when a key changes after being inserted in a
 * {@code Map}.
 */
public class MedicamentoMutavel {

    private String codigo;
    private final String nome;

    public MedicamentoMutavel(String codigo, String nome) {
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

    public void setCodigo(String codigo) {
        if (codigo == null) {
            throw new IllegalArgumentException("codigo nao pode ser null");
        }
        this.codigo = codigo;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MedicamentoMutavel m)) {
            return false;
        }
        return codigo.equals(m.codigo);
    }

    @Override
    public int hashCode() {
        return codigo.hashCode();
    }
}
