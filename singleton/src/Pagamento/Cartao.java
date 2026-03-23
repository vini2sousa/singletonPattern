package Pagamento;


public class Cartao implements MetodoPagamento {
    public void processar(double valor) {
        System.out.println("Pagamento de R$" + valor + " via Cartão: Autorizando com a operadora...");
    }

}