public class Main {
    public static void main(String[] args) {
        Pedido pedido1 = new Pedido(new CartaoCredito());
        pedido1.mostrarPagamento(pedido1.calcularTotal(200));

        Pedido pedido2 = new Pedido(new Pix());
        pedido2.mostrarPagamento(pedido2.calcularTotal(200));

        Pedido pedido3 = new Pedido(new Boleto());
        pedido3.mostrarPagamento(pedido3.calcularTotal(200));

        pedido1.trocarEstrategia(new Pix());
        pedido1.mostrarPagamento(pedido1.calcularTotal(200));
    }
}