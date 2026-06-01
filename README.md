# Sistema de Chamados TI

Fila de prioridade para chamados do departamento de Tecnologia da Informação, implementada manualmente com lista encadeada (sem uso de `PriorityQueue`).

## Estrutura do Projeto

```
sistema-chamados/
├── pom.xml
└── src/
    └── main/
        └── java/
            └── br/com/ti/chamados/
                ├── Chamado.java           # Entidade do chamado
                ├── No.java               # Nó interno da lista encadeada
                ├── SistemaDeChamado.java  # Fila de prioridade (UML)
                └── Main.java             # Menu interativo no terminal
```

## Regras de Prioridade

- **Maior valor = mais urgente** (ex: prioridade 5 é atendida antes de prioridade 1).
- **Empate de prioridade**: prevalece a ordem de criação (o mais antigo é atendido primeiro — comportamento FIFO).

## Como Executar

### Pré-requisitos
- Java 17+
- Maven 3.6+

### Via Maven (recomendado)
```bash
mvn compile exec:java -Dexec.mainClass="br.com.ti.chamados.Main"
```

### Gerar e rodar o JAR
```bash
mvn package
java -jar target/sistema-chamados.jar
```

### Pelo IntelliJ IDEA
1. **File → Open** → selecione a pasta `sistema-chamados`
2. O IntelliJ detectará o `pom.xml` automaticamente — clique em **Load Maven Project**
3. Abra `Main.java` e clique no botão **▶ Run**

## Funcionalidades do Menu

| Opção | Descrição |
|-------|-----------|
| 1 | Adicionar um novo chamado (descrição + prioridade) |
| 2 | Atender (remover) o próximo chamado da fila |
| 3 | Consultar o próximo sem removê-lo |
| 4 | Ver quantidade total de chamados na fila |
| 5 | Listar todos os chamados na ordem de atendimento |
| 0 | Encerrar o sistema |

## Diagrama UML Implementado

```
┌─────────────────────────────────┐        ┌─────────────────────┐
│        SistemaDeChamado         │        │       Chamado        │
├─────────────────────────────────┤        ├─────────────────────┤
│ adicionar(chamado:Chamado)      │◆──────▶│ -prioridade: int    │
│ proximo(): Chamado              │        │ -descricao: String  │
│ consultarOProximo(): Chamado    │        └─────────────────────┘
│ tamanho(): long                 │
└─────────────────────────────────┘
```
