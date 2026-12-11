# ATAD 2026/27 · Laboratório 8 — Uso de coleções

| | |
|---|---|
| **Unidade curricular** | Algoritmos e Tipos Abstratos de Dados |
| **Semana** | 10 (aplica a matéria da semana 9) |
| **Duração** | 1 h 45 min |
| **Meio** | IntelliJ IDEA, Maven, JDK 21 (ou o disponível na sala) |
| **Conteúdo de suporte** | Tópicos 27–30: ADTs-coleção, contratos, uso pelo contrato e genéricos |
| **Trabalho** | Individual ou em grupo de 2 (à escolha dos estudantes) |

---

## 1. Usar coleções, não as implementar

Neste bloco viste que uma coleção se define pelo **contrato** — a política de acesso, as operações, as pré/pós-condições e os erros — e não pela representação. Neste laboratório és **cliente**: usas os contratos de `Stack`, `Queue`, `List` e `Map` da biblioteca da UC, sem escrever implementações de ADTs.

A biblioteca (`com.brunomnsilva:adt`) já está declarada no `pom.xml` e fornece os contratos e as implementações. Não precisas de ver o código das implementações: escolhes uma pelo nome na linha do `new` e o resto do código fala apenas com o contrato.

> [!IMPORTANT]
> - Só a linha do `new` nomeia a implementação (`new StackArrayList<>()`, `new QueueLinkedList<>()`, …);
> - as variáveis e os parâmetros são sempre do tipo do **contrato** (`Stack`, `Queue`, `List`, `Map`);
> - as coleções da UC **não têm iteradores**: não podes usar `for-each`; percorres com `get`/`size` (ou com as operações da política, no caso de pilhas e filas).

> [!NOTE]
> Nesta UC os testes unitários servem para validar **contratos de ADTs**. Este laboratório é de **uso**: não há testes fornecidos. Validas os programas **manualmente**, comparando a saída com as entradas e saídas esperadas deste enunciado.

### Objetivos

No final deste laboratório deves ser capaz de:

1. Usar `Stack`, `Queue`, `List` e `Map` **apenas pelo contrato**;
2. Escolher a coleção e a implementação sem prender o cliente a uma representação;
3. Escrever métodos **genéricos** sobre os contratos;
4. Respeitar as pré-condições (valores `null`, coleções vazias, índices);
5. Explicar, na prática, porque é que as chaves de um `Map` precisam de `equals`/`hashCode` coerentes e estáveis.

---

## 2. O que é fornecido

| Ficheiro | Estado |
| --- | --- |
| `pom.xml` | projeto Maven com a biblioteca da UC; não alterar |
| `ProgramaStack.java` | programa; completar `estaBalanceado` |
| `ProgramaQueue.java` | programa; completar `contem` e `inverter` |
| `ProgramaList.java` | programa; completar `removerTodos` |
| `ProgramaMap.java` | programa de demonstração do `Map`; não alterar |
| `Medicamento.java` | entidade; completar `equals`/`hashCode` |
| `MedicamentoMutavel.java` | entidade com código mutável; fornecida |

```text
atad-lab8/
├── pom.xml
└── src/main/java/pt/estsetubal/atad/lab8/
    ├── ProgramaStack.java
    ├── ProgramaQueue.java
    ├── ProgramaList.java
    ├── ProgramaMap.java
    ├── Medicamento.java
    └── MedicamentoMutavel.java
```

> [!IMPORTANT]
> Os `main` e as entradas de exemplo são a **especificação executável** deste laboratório: não os alteres. Se a saída não coincidir com a esperada, corrige o método em falta.

---

## 3. Plano da sessão

| Parte | Tarefa | Tempo |
| :---: | --- | :---: |
| 1 | Clonar, compilar e correr os programas | 10 min |
| 2 | `ProgramaStack`: parênteses balanceados | 25 min |
| 3 | `ProgramaQueue`: `contem` e `inverter` | 25 min |
| 4 | `ProgramaList`: remover todas as ocorrências | 20 min |
| 5 | `ProgramaMap`: chaves, `equals`/`hashCode` e chave mutável | 20 min |
| 6 | Fecho: checklist e extensão | 5 min |

---

## 4. Parte 1 — Clonar o projeto (10 min)

1. Na página do repositório (Moodle ou GitHub), copia o URL do projeto;
2. `File` → `New` → `Project from Version Control…`;
3. Aceita o carregamento do projeto **Maven** a partir do `pom.xml`;
4. Cria o ficheiro `notas.md` na raiz do projeto;
5. Executa cada programa (`ProgramaStack`, `ProgramaQueue`, `ProgramaList`, `ProgramaMap`).

> [!NOTE]
> **Notas preliminares:**
> - O projeto compila; as saídas ainda não são as esperadas — é normal, os métodos estão por implementar;
> - A dependência da biblioteca (`com.brunomnsilva:adt`) já está no `pom.xml`;
> - As respostas às questões vão para `notas.md`.

---

## 5. Parte 2 — `ProgramaStack`: parênteses balanceados (25 min)

Implementa `ProgramaStack.estaBalanceado(String)`.

Regras:

- Considera apenas os parênteses `()`, os parênteses retos `[]` e as chavetas `{}`; os restantes caracteres são ignorados;
- cada fecho tem de corresponder à **abertura mais recente** ainda não fechada;
- uma abertura sem fecho, um fecho sem abertura ou um par trocado tornam o texto inválido;
- o texto vazio é válido.

Usa uma `Stack<Character>`:

```java
Stack<Character> pilha = new StackArrayList<>();
```

### Saídas esperadas

| Entrada | Saída |
| --- | --- |
| `""` | `true` |
| `"()"` | `true` |
| `"()[]{}"` | `true` |
| `"({[]})"` | `true` |
| `"a(b[c]{d})e"` | `true` |
| `"("` | `false` |
| `")"` | `false` |
| `"([)]"` | `false` |

**a)** Implementa o método e corre `ProgramaStack`.

**b)** Que operações da `Stack` usaste? Porque é que a `Stack` é a escolha natural para este problema?

---

## 6. Parte 3 — `ProgramaQueue`: `contem` e `inverter` (25 min)

A `Queue` não tem iterador nem `contains`: para a percorrer, é preciso retirar e voltar a inserir. É isso que vais fazer.

### 6.1. `contem`

Implementa `ProgramaQueue.contem(Queue<E>, E)` de modo a devolver se o valor existe **sem alterar a ordem** da fila.

- Usa `size()`, `dequeue()` e `enqueue()`;
- no fim, a fila tem de ter os mesmos elementos, pela mesma ordem;
- compara com `equals`.

### 6.2. `inverter`

Implementa `ProgramaQueue.inverter(Queue<E>)`, que inverte a ordem dos elementos da fila, usando uma `Stack<E>` auxiliar.

> O `toString` da `Queue` faz parte do contrato: mostra a fila da frente para a cauda e não a altera. É por isso que o programa imprime a fila diretamente.

### Saídas esperadas

| Operação | Saída |
| --- | --- |
| `contem([A, B, C], "B")` | `true`, fila `[A, B, C]` |
| `contem([A, B, C], "Z")` | `false`, fila `[A, B, C]` |
| `contem([], "A")` | `false` |
| `inverter([A, B, C])` | `[C, B, A]` |
| `contem([1, 2, 3], 2)` | `true` |
| `inverter([1, 2, 3])` | `[3, 2, 1]` |

**a)** Implementa os dois métodos e corre `ProgramaQueue`.

**b)** Quantas vezes, no máximo, precisas de fazer `dequeue`/`enqueue` em `contem`? Porque é que a fila fica na ordem original?

---

## 7. Parte 4 — `ProgramaList`: remover todas as ocorrências (20 min)

Implementa `ProgramaList.removerTodos(List<E>, E)`, que remove **todas as ocorrências** de `alvo` da lista, preservando a ordem relativa dos restantes.

- Usa `get(i)`, `size()` e `remove(i)`;
- **não uses `for-each`**: a `List` da UC não tem iterador;
- **não uses `contains`**: o contrato não o tem; a comparação é feita por ti, com `equals`.

### Tabela a preencher

| Lista inicial | `alvo` | Abordagem direta (início → fim) | Iteração invertida (fim → início) |
| --- | --- | --- | --- |
| `[A, B, A, A]` | `"A"` | | |
| `[A, A, A]` | `"A"` | | |
| `[A, B, C]` | `"Z"` | | |

**a)** Implementa `removerTodos` com a **abordagem direta**: `i` de `0` a `size()-1`; se `lista.get(i).equals(alvo)`, faz `lista.remove(i)` e continua com `i++`. Corre `ProgramaList` e preenche a coluna «abordagem direta».

**b)** Implementa agora com a **iteração invertida**: `i` de `size()-1` a `0`. Corre outra vez e preenche a coluna «iteração invertida».

**c)** Porque é que a abordagem direta falha? Explica com o caso `[A, B, A, A]`.

---

## 8. Parte 5 — `ProgramaMap`: chaves e igualdade (20 min)

O contrato do `Map` exige que as chaves tenham `equals` e `hashCode` **coerentes**; as implementações não validam esta pré-condição e o comportamento é **indefinido** se for violada. Vais observar isso na prática.

### 8.1. Antes de implementar `equals`/`hashCode`

Corre `ProgramaMap` com `Medicamento` ainda sem `equals`/`hashCode` e regista as saídas em `notas.md`.

### 8.2. Implementar e voltar a correr

Completa `equals` e `hashCode` em `Medicamento`, com base no `codigo` (o nome **não** faz parte da identidade), e corre outra vez.

### Saídas esperadas

| Momento | Saída |
| --- | --- |
| Antes de `equals`/`hashCode` | `Medicamento: null` |
| Depois de `equals`/`hashCode` | `Medicamento: 10` |
| Chave mutável | `chave mutavel: null` |

**a)** Porque é que, antes de implementares `equals`/`hashCode`, `get(new Medicamento("M1", …))` devolve `null`? O que é a «igualdade de referência»?

**b)** Depois da implementação, porque é que o mesmo `get` encontra o valor `10`?

**c)** Com `MedicamentoMutavel`, porque é que `get` deixa de encontrar a chave depois de alterar o código? Relaciona com a pré-condição e com o bloco 5 (objetos mutáveis partilhados).

**d)** O comportamento no caso da chave mutável e no caso em que `equals`/`hashCode` não estão implementados é garantido pelo contrato? Justifica.

---

## 9. Fecho

- [ ] Os quatro programas produzem as saídas esperadas;
- [ ] Usei sempre os contratos (`Stack`, `Queue`, `List`, `Map`) e só o `new` nomeia a implementação;
- [ ] Não usei `for-each` nem `contains` na `List`;
- [ ] Sei explicar porque é que `contem` preserva a ordem e porque é que a remoção do início para o fim falha;
- [ ] A tabela da Parte 4 está preenchida com as duas abordagens;
- [ ] Sei explicar porque é que a chave mutável «desaparece»;
- [ ] O `notas.md` tem as respostas e os registos dos testes manuais.

---

## 10. Extensão (se terminares antes)

No bloco 4 estudaste a **ordenação natural** através do contrato `Comparable` (`compareTo`). Vais agora juntá-la aos genéricos.

Cria uma classe `ProgramaOrdenacao` com o método

```java
static <T extends Comparable<T>> void ordenar(List<T> lista)
```

e um `main` que:

1. cria uma `List<String>` com algumas palavras, chama `ordenar` e imprime a lista;
2. substitui a lista de strings por uma `List<Medicamento>`, volta a chamar `ordenar` — **o método não muda** — e imprime os nomes por ordem.

Exemplo do primeiro passo:

```java
List<String> nomes = new ListArrayList<>();
nomes.add("C");
nomes.add("A");
nomes.add("B");

ordenar(nomes);
System.out.println(nomes);   // [A, B, C]
```

Para o segundo passo, `Medicamento` tem de implementar `Comparable<Medicamento>` com uma ordem natural — por exemplo, por nome (e, em caso de empate, pelo código). Atenção à coerência com `equals` (bloco 4): `equals` é por código; se ordenares por nome, discute em `notas.md` o que acontece a dois medicamentos com o mesmo nome e códigos diferentes.

- `<T extends Comparable<T>>` é um **parâmetro de tipo limitado**: só aceita tipos que sabem comparar-se entre si (`String`, `Integer`, e `Medicamento` depois de implementar `Comparable`);
- usa `get`/`set`/`size` e `compareTo` (por exemplo, ordenação por seleção ou por inserção);
- não uses iterador nem `Collections.sort`;
- a ordenação e a manipulação da lista fazem parte da avaliação da UC.

---

## 11. Erros comuns

| Erro | Efeito | Como detetar |
| --- | --- | --- |
| Declarar `StackArrayList`/`QueueLinkedList` em vez do contrato | cliente preso à implementação | só o `new` deve nomear a implementação |
| Usar `for-each` numa `List` da UC | não compila (não há iterador) | usar `get`/`size` |
| Usar `contains` na `List` | não compila (não está no contrato) | escrever a pesquisa com `get`/`equals` |
| `contem` sem repor a fila | a fila fica alterada | comparar a ordem depois da chamada |
| Remover no ciclo do início para o fim | salta elementos | entrada `[A, B, A, A]` |
| Chave sem `equals`/`hashCode` | `get` não encontra a chave | `ProgramaMap`, antes/depois |
| Alterar a chave depois do `put` | a chave deixa de ser encontrada | `ProgramaMap`, caso mutável |
| Parâmetros `null` nos métodos (`texto`, `fila`, `alvo`, `lista`) | falha silenciosa ou `NullPointerException` | validar no início e lançar `IllegalArgumentException` |
| Passar `null` como elemento/chave | `IllegalArgumentException` | construtores e coleções |

---

## 12. Referências

- Slides do bloco 8 (semana 9) — disponíveis no Moodle;
- Ficha 8 — exercícios de aula da semana 9;
- Javadoc da biblioteca `com.brunomnsilva:adt`;
- Apache Maven — *Getting Started*: <https://maven.apache.org/guides/getting-started/>.
