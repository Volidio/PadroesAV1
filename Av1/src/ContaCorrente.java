public class ContaCorrente extends Conta implements Tributavel {

    private static final double TARIFA_SAQUE = 0.50;
    private static final double ALIQUOTA_IMPOSTO = 0.01;

    public ContaCorrente(int agencia, int numero, double saldoInicial) {
        super(agencia, numero, saldoInicial);
    }

    @Override
    public boolean sacar(double valor) {
        double valorASacar = valor + TARIFA_SAQUE;
        if (this.saldo >= valorASacar && valor > 0) {
            this.saldo -= valorASacar;
            System.out.println("Saque de R$" + valor + " (c/ taxa de R$" + TARIFA_SAQUE + ") realizado. Saldo atual: R$" + this.saldo);
            return true;
        }
        System.out.println("Saque de R$" + valor + " falhou. Saldo insuficiente.");
        return false;
    }

    @Override
    public double getValorImposto() {
        return this.saldo * ALIQUOTA_IMPOSTO;
    }
}