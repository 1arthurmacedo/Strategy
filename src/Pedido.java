public class Pedido {
    private Strategy estrategia;

    public Pedido(Strategy estrategia) {
        this.estrategia = estrategia;
    }
    public double calcularTotal(double valor) {
        return estrategia.preco(valor);
    }
    public void trocarEstrategia (Strategy estrategia) {
        this.estrategia = estrategia;
    }
    public void mostrarPagamento(double valor) {
        System.out.println(estrategia.getNome() + " | Resultado: " + valor + " R$");
    }
}
