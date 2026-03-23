package Pagamento;

public class Pedido {
    private double valor;
    private MetodoPagamento estrategia;

    public Pedido(String nomeMetodo, double valor) {
        this.valor = valor;
        try {
            Class<?> classe = Class.forName("Pagamento.refatorado." + nomeMetodo);
            this.estrategia = (MetodoPagamento) classe.getDeclaredConstructor().newInstance();
        } catch (Exception ex) {
            System.err.println("Método de pagamento inválido!");
            this.estrategia = null;
        }
    }

    public void finalizarPedido() {
        if (estrategia != null) {
            estrategia.processar(this.valor);
        }
    }
}