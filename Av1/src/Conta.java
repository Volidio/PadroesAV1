public abstract class Conta {

    private int agencia;
    private int numero;
    protected double saldo;

    public Conta(int agencia, int numero, double saldoInicial) {
        if (agencia <= 0 || numero <= 0) {
            throw new IllegalArgumentException("Agência e número da conta devem ser positivos.");
        }
        this.agencia = agencia;
        this.numero = numero;
        this.saldo = saldoInicial;
        System.out.println("Conta criada: Agência " + agencia + ", Número " + numero + ", Saldo Inicial R$" + saldoInicial);
    }

    public int getAgencia() {
        return agencia;
    }

    public int getNumero() {
        return numero;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
            System.out.println("Depósito de R$" + valor + " realizado. Saldo atual: R$" + this.saldo);
        }
    }

    public abstract boolean sacar(double valor);

    public boolean transferir(double valor, Conta destino) {
        if (this.sacar(valor)) {
            destino.depositar(valor);
            System.out.println("Transferência de R$" + valor + " realizada para conta " + destino.getNumero());
            return true;
        }
        System.out.println("Falha na transferência: Saldo insuficiente ou valor inválido.");
        return false;
    }
}
