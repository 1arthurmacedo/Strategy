public class Pix implements Strategy {
    private String nome = "Pix";

    @Override
    public double preco(double valor) {
        return valor - (valor * 0.1);
    }
    @Override
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
