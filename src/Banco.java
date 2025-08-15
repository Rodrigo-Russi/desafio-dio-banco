
import java.util.ArrayList;
import java.util.List;

public class Banco {

    private final List<Conta> contas; // referência final

    public Banco() {
        this.contas = new ArrayList<>(); // inicialização obrigatória
    }

    // Adiciona uma conta à lista
    public void adicionarConta(Conta conta) {
        contas.add(conta); // permitido mesmo sendo final
    }

    // Busca uma conta pelo número
    public Conta buscarConta(int numero) {
        for (Conta c : contas) {
            if (c.getNumero() == numero) {
                return c;
            }
        }
        return null;
    }

    // Lista todas as contas do banco
    public void listarContas() {
        for (Conta c : contas) {
            System.out.printf("Conta %d - Titular: %s - Saldo: %.2f\n",
                    c.getNumero(), c.getCliente().getNome(), c.getSaldo());
        }
    }
}
