package Banco;

public class ContaPoupanca extends Conta {

    private static final double JUROS = 0.01; // 1% de rendimento por mês

    public ContaPoupanca(Cliente cliente) {
        super(cliente);
    }

    public void renderJuros() {
        saldo += saldo * JUROS;
        System.out.printf("Rendimento aplicado! Novo saldo: R$ %.2f%n", saldo);
    }

    @Override
    public void imprimirExtrato() {
        System.out.println("=== Extrato Conta Poupança ===");
        super.imprimirInfosComuns();
    }
}
