public class Main {
    public static void main(String[] args) {
        System.out.println("--- INÍCIO DA SIMULAÇÃO ---\n");

        ContaCorrente cc = new ContaCorrente(1, 1001, 500.00);
        ContaPoupanca cp = new ContaPoupanca(1, 2002, 1200.00);

        Cliente cliente = new Cliente("Scrimblo Jones", "049.620.234-03");
        cliente.adicionaConta(cc);
        cliente.adicionaConta(cp);
        System.out.println("\nCliente: " + cliente.getNome() + " tem " + cliente.getContas().size() + " contas.");

        System.out.println("\n--- SIMULAÇÃO DE OPERAÇÕES ---\n");


        System.out.println("Saldo CC antes do saque: R$" + cc.getSaldo());
        cc.sacar(100.00);

        System.out.println("Saldo CP antes do saque: R$" + cp.getSaldo());
        cp.sacar(200.00);

        cc.depositar(50.50);

        System.out.println("\nIniciando transferência de CC para CP...");
        cc.transferir(150.00, cp);

        System.out.println("Saldo Final Conta Corrente (CC): R$" + cc.getSaldo()); // 299.50
        System.out.println("Saldo Final Conta Poupanca (CP): R$" + cp.getSaldo()); // 1150.00


        CalculadorDeImpostos calc = new CalculadorDeImpostos();

        calc.calculaImposto(cc);

        System.out.println("\n--- FIM DA SIMULAÇÃO ---");
    }
}