public class Casa extends Imovel {

    public Casa(String endereco, int numero, Proprietario proprietario) {
        super(endereco, numero, proprietario);
    }

    @Override
    public String estaAlugado() {
        return alugado ? "A casa está alugada." : "A casa está disponível.";
    }

    @Override
    public int calcularAluguel(int meses) {
        return 1500 * meses; // valor fixo para casa
    }
}
