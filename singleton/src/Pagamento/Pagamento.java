package Pagamento;

public class Pagamento {
    public static void main(String[] args) {
        Pedido pedido1 = new Pedido("Pix", 150.00);
        pedido1.finalizarPedido();

        Pedido pedido2 = new Pedido("Cartao", 350.50);
        pedido2.finalizarPedido();
    }
}