public class ClienteVip extends Cliente {
    protected String numeroCartao;

    public ClienteVip(String nome, double valorCompra, String numeroCartao) {
        super(nome, valorCompra);
        this.numeroCartao = numeroCartao;
    }

    @Override
    public double calcularPagamento() {
        return this.valorCompra * 0.90; 
    }

    @Override
    public String toString() {
        return "Vip: Nome: " + nome + " | Cartão: " + numeroCartao + " | A Pagar: R$ " + calcularPagamento();
    }
}