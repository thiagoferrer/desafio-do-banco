package Banco;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class Banco {
    private final String nome;
    private final List<Conta> contas = new ArrayList<>();

    public Banco(String nome) {
        this.nome = nome;
    }

    public void adicionarConta(Conta conta) {
        contas.add(conta);
    }

    public void imprimirExtratos() {
        System.out.println("=== Extratos do Banco: " + nome + " ===");
        for (Conta c : contas) {
            c.imprimirExtrato();
            System.out.println("----------------------------");
        }
    }
}
