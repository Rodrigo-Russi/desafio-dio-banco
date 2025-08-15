
public class ContaCorrente extends Conta {

    private double limite;

    public ContaCorrente(Cliente cliente, double limite) {
        super(cliente);
        this.limite = limite;
    }

    @Override
    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de saque inválido!");
            return;
        }
        if (saldo + limite >= valor) {
            saldo -= valor;
            historico.add(String.format("Saque: -%.2f", valor));
        } else {
            System.out.println("Saldo e limite insuficientes!");
        }
    }

    public double getLimite() {
        return limite;
    }

    public void setLimite(double limite) {
        this.limite = limite;
    }
}
