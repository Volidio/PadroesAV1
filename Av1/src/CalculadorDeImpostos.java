public class CalculadorDeImpostos {

    public void calculaImposto(Tributavel t) {
        double imposto = t.getValorImposto();

        System.out.println("\n--- Calculador de Impostos ---");
        System.out.println("Objeto tributável (Tipo: " + t.getClass().getSimpleName() + ")");
        System.out.println("Valor do Imposto a pagar: R$" + String.format("%.2f", imposto));
        System.out.println("-----------------------------\n");
    }
}
