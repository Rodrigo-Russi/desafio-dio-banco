
public class Main {

    public static void main(String[] args) {
        Banco banco = new Banco();

        Cliente cliente1 = new Cliente("Rodrigo");
        Cliente cliente2 = new Cliente("Ana");

        ContaCorrente cc1 = new ContaCorrente(cliente1, 500); // limite de 500
        ContaPoupanca cp1 = new ContaPoupanca(cliente2, 1.0); // rendimento 1%

        banco.adicionarConta(cc1);
        banco.adicionarConta(cp1);

        // Operações
        cc1.depositar(1000);
        cc1.sacar(200);
        cc1.transferir(300, cp1);

        cp1.renderJuros();

        // Extratos
        cc1.imprimirExtrato();
        cp1.imprimirExtrato();

        // Listar contas no banco
        System.out.println("\n=== Contas no Banco ===");
        banco.listarContas();
    }
}
