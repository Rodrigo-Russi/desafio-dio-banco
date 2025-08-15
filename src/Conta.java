
import java.util.ArrayList;
import java.util.List;

public abstract class Conta implements IConta {

    private static final int AGENCIA_PADRAO = 1;
    private static int SEQUENCIAL = 1;

    protected int agencia;
    protected int numero;
    protected double saldo;
    protected Cliente cliente;
    protected List<String> historico;

    public Conta(Cliente cliente) {
        this.agencia = AGENCIA_PADRAO;
        this.numero = SEQUENCIAL++;
        this.cliente = cliente;
        this.saldo = 0.0;
        this.historico = new ArrayList<>();
    }

    @Override
    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de saque inválido!");
            return;
        }
        if (saldo >= valor) {
            saldo -= valor;
            historico.add(String.format("Saque: -%.2f", valor));
        } else {
            System.out.println("Saldo insuficiente!");
        }
    }

    @Override
    public void depositar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de depósito inválido!");
            return;
        }
        saldo += valor;
        historico.add(String.format("Depósito: +%.2f", valor));
    }

    @Override
    public void transferir(double valor, IConta contaDestino) {
        if (valor <= 0) {
            System.out.println("Valor de transferência inválido!");
            return;
        }
        if (saldo >= valor) {
            this.sacar(valor);
            contaDestino.depositar(valor);
            historico.add(String.format("Transferência: -%.2f para conta %d", valor, contaDestino.getNumero()));
        } else {
            System.out.println("Saldo insuficiente para transferência!");
        }
    }

    protected void imprimirInfosComuns() {
        System.out.println("Titular: " + cliente.getNome());
        System.out.println("Agência: " + agencia);
        System.out.println("Número: " + numero);
        System.out.printf("Saldo: %.2f\n", saldo);
    }

    @Override
    public void imprimirExtrato() {
        System.out.println("\n=== Extrato ===");
        imprimirInfosComuns();
        if (historico.isEmpty()) {
            System.out.println("Nenhuma movimentação.");
        } else {
            for (String registro : historico) {
                System.out.println(registro);
            }
        }
    }

    // Getters
    @Override
    public int getNumero() {
        return numero;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public double getSaldo() {
        return saldo;
    }
}
