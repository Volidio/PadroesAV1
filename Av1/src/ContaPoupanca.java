public class ContaPoupanca extends Conta {

    public ContaPoupanca(int agencia, int numero, double saldoInicial) {
        super(agencia, numero, saldoInicial);
    }

    @Override
    public boolean sacar(double valor) {
        if (this.saldo >= valor && valor > 0) {
            this.saldo -= valor;
            System.out.println("Saque de R$" + valor + " (sem taxa) realizado. Saldo atual: R$" + this.saldo);
            return true;
        }
        System.out.println("Saque de R$" + valor + " falhou. Saldo insuficiente.");
        return false;
    }

}