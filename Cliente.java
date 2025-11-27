public abstract class Cliente {
    protected String nome;
    protected double valorCompra;

    public Cliente(String nome, double valorCompra) {
        this.nome = nome;
        this.valorCompra = valorCompra;
    }
    public abstract double calcularPagamento();

    public String getNome() {
        return nome;
    }
}