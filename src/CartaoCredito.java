public class CartaoCredito implements Strategy {
    private String nome = "Cartãode Crédito";
    @Override
    public double preco(double valor) {
        return valor + (valor * 0.05);
    }
    @Override
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
