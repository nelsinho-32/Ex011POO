import java.util.ArrayList;
import java.util.List;

public class Mercadinho {
    private List<Cliente> clientes;

    public Mercadinho() {
        this.clientes = new ArrayList<>();
    }

    public void adicionarCliente(Cliente cliente) {
        this.clientes.add(cliente);
        System.out.println("Cliente " + cliente.getNome() + " adicionado.");
    }

    public void imprimirClientes() {
        System.out.println("\nRelatório: ");
        for (Cliente c : clientes) {
            System.out.println(c.toString());
        }
    }

    public double calcularTotal() {
        double total = 0;
        for (Cliente c : clientes) {
            total += c.calcularPagamento();
        }
        return total;
    }
}
