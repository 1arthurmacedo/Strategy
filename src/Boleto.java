public class Boleto implements Strategy {
    private String nome = "Boleto";

    @Override
    public double preco(double valor) {
        return valor - (valor * 0.05) + 2;
    }
    @Override
    public String getNome() {
        return nome;
    }
}
