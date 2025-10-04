
public class Cliente {
    private String nome;
    private String cpf;
    private boolean prioridade;
    private int numeroSenha;

    public Cliente(String nome, String cpf, boolean prioridade, int numeroSenha) {
        this.nome = nome;
        this.cpf = cpf;
        this.prioridade = prioridade;
        this.numeroSenha = numeroSenha;
    }

    @Override
    public String toString() {
        return "Cliente [nome=" + nome + ", cpf=" + cpf + ", prioridade=" + prioridade + ", numeroSenha=" + numeroSenha
                + "]";
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public boolean isPrioridade() {
        return prioridade;
    }

    public void setPrioridade(boolean prioridade) {
        this.prioridade = prioridade;
    }

    public int getNumeroSenha() {
        return numeroSenha;
    }

    public void setNumeroSenha(int numeroSenha) {
        this.numeroSenha = numeroSenha;
    }

}
