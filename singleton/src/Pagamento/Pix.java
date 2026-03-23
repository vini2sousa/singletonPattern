import Pagamento.MetodoPagamento;

public class Pix implements MetodoPagamento {
    public void processar(double valor) {
        System.out.println("Pagamento de R$" + valor + " via PIX: Gerando QR Code...");
    }

}

