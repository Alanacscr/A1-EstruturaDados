public class FilaAtendimento {
    private Cliente[] fila;
    private int tamanho;
    private int capacidade;

    public FilaAtendimento(int capacidade) {
        this.capacidade = capacidade;
        this.fila = new Cliente[capacidade];
        this.tamanho = 0;
    }

    public boolean estaVazia() {
        return tamanho == 0;
    }

    public boolean estaCheia() {
        return tamanho == capacidade;
    }

    public int tamanho() {
        return tamanho;
    }

    public boolean adicionarCliente(Cliente cliente) {
        if (estaCheia()) {
            System.out.println("Fila cheia! Não é possível adicionar " + cliente.getNome());
            return false;
        }

        if (!cliente.isPrioridade()) {
            // Cliente sem prioridade vai para o fim da fila
            fila[tamanho] = cliente;
        } else {
            // Cliente prioritário fura a fila
            int pos = tamanho;
            for (int i = 0; i < tamanho; i++) {
                if (!fila[i].isPrioridade()) {
                    pos = i;
                    break;
                }
            }
            
            for (int j = tamanho; j > pos; j--) {
                fila[j] = fila[j - 1];
            }
            fila[pos] = cliente;
        }

        tamanho++;
        return true;
    }

    public Cliente consultarProximo() {
        if (estaVazia()) {
            return null;
        }
        return fila[0];
    }

    public Cliente atenderCliente() {
        if (estaVazia()) {
            return null;
        }
        Cliente clienteAtendido = fila[0];
        for (int i = 0; i < tamanho - 1; i++) {
            fila[i] = fila[i + 1];
        }
        fila[tamanho - 1] = null;
        tamanho--;
        return clienteAtendido;
    }

    // Consulta a posição de um cliente pelo CPF ou nome
    public int consultarPosicao(String cpfOuNome) {
        for (int i = 0; i < tamanho; i++) {
            if (fila[i].getCpf().equals(cpfOuNome) || fila[i].getNome().equalsIgnoreCase(cpfOuNome)) {
                return i + 1; // posição começa em 1
            }
        }
        return -1; // não encontrado
    }
}
