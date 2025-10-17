public abstract class Imovel {
    protected String endereco;
    protected int numero;
    protected boolean alugado;
    protected Proprietario proprietario;

    // Construtor
    public Imovel(String endereco, int numero, Proprietario proprietario) {
        this.endereco = endereco;
        this.numero = numero;
        this.proprietario = proprietario;
        this.alugado = false; // padrão: começa disponível
    }

    // Getters e Setters controlados
    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public boolean isAlugado() {
        return alugado;
    }

    public void setAlugado(boolean alugado) {
        this.alugado = alugado;
    }

    public Proprietario getProprietario() {
        return proprietario;
    }

    // Métodos abstratos (devem ser implementados nas subclasses)
    public abstract String estaAlugado();

    // Método comum a todos
    public String contatoProprietario() {
        return "Nome: " + proprietario.getNome() + ", Telefone: " + proprietario.getTelefone();
    }

    // Método para calcular o valor total do aluguel
    public int calcularAluguel(int meses) {
        return 1000 * meses; // valor base genérico
    }
}
