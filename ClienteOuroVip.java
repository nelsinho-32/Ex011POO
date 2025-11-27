// Herda de VIP para aproveitar o atributo 'numeroCartao'
public class ClienteOuroVip extends ClienteVip {
    private String endereco;

    public ClienteOuroVip(String nome, double valorCompra, String numeroCartao, String endereco) {
        super(nome, valorCompra, numeroCartao);
        this.endereco = endereco;
    }

    @Override
    public double calcularPagamento() {
        return this.valorCompra * 0.85; 
    }

    @Override
    public String toString() {
        return "OuroVip: Nome: " + nome + " | Endereço: " + endereco + " | A Pagar: R$ " + calcularPagamento();
    }
}