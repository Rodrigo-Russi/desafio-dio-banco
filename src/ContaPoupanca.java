
public class ContaPoupanca extends Conta {

    private double rendimentoMensal; // em porcentagem

    public ContaPoupanca(Cliente cliente, double rendimentoMensal) {
        super(cliente);
        this.rendimentoMensal = rendimentoMensal;
    }

    public void renderJuros() {
        double valorRendido = saldo * (rendimentoMensal / 100);
        saldo += valorRendido;
        historico.add(String.format("Rendimento mensal: +%.2f", valorRendido));
    }

    public double getRendimentoMensal() {
        return rendimentoMensal;
    }

    public void setRendimentoMensal(double rendimentoMensal) {
        this.rendimentoMensal = rendimentoMensal;
    }
}
