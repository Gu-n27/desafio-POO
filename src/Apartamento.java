public class Apartamento extends Imovel {

    public Apartamento(String endereco, int numero, Proprietario proprietario) {
        super(endereco, numero, proprietario);
    }

    @Override
    public String estaAlugado() {
        return alugado ?
                "O apartamento de número " + numero + " está alugado." :
                "O apartamento de número " + numero + " está disponível.";
    }

    @Override
    public int calcularAluguel(int meses) {
        return 1200 * meses; // valor fixo para apartamento
    }
}
