import Banco.*;

public class Main {
    public static void main(String[] args) {
        Banco banco = new Banco("Meu Banco Digital");

        // Criando cliente
        Cliente thiago = new Cliente("Thiago Carvalho Ferrer");

        // Criando contas
        Conta cc = new ContaCorrente(thiago);
        ContaPoupanca poupanca = new ContaPoupanca(thiago);

        banco.adicionarConta(cc);
        banco.adicionarConta(poupanca);

        // Operações
        cc.depositar(500);
        poupanca.depositar(200);

        cc.transferir(150, poupanca);

        poupanca.renderJuros(); // Aplica rendimento na poupança

        // Imprimindo extratos
        banco.imprimirExtratos();
    }
}
