public class ClienteRegular extends Cliente {

    public ClienteRegular(String nome, double valorCompra) {
        super(nome, valorCompra);
    }

    @Override
    public double calcularPagamento() {
        return this.valorCompra; 
    }
    
    @Override
    public String toString() {
        return "Regular: Nome: " + nome + " | Valor Original: R$ " + valorCompra + " | A Pagar: R$ " + calcularPagamento();
    }
}