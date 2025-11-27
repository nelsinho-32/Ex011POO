public class Main {
    public static void main(String[] args) {
        Mercadinho mercadinho = new Mercadinho();

        Cliente regular1 = new ClienteRegular("João", 100.00);
        
        Cliente vip1 = new ClienteVip("Maria", 200.00, "1234-5678");
        
        Cliente ouro1 = new ClienteOuroVip("Carlos ", 300.00, "9876-5432", "Rua das Acácias, 10");
        
        Cliente regular2 = new ClienteRegular("Ana", 50.00);

        mercadinho.adicionarCliente(regular1);
        mercadinho.adicionarCliente(vip1);
        mercadinho.adicionarCliente(ouro1);
        mercadinho.adicionarCliente(regular2);

        mercadinho.imprimirClientes();
        System.out.println("\nValor Total das Vendas (com descontos): R$ " + mercadinho.calcularTotal());
    }
}