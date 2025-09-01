# 🏦 Banco Digital em Java

Um sistema bancário completo desenvolvido em Java com interface de linha de comando (CLI) que permite gerenciar clientes, contas correntes e poupanças com operações financeiras básicas.

## ✨ Funcionalidades

- **👥 Gestão de Clientes**: Criar e gerenciar clientes do banco
- **💳 Múltiplas Contas**: Suporte a contas correntes e poupanças
- **💰 Operações Bancárias**:
    - Depósitos
    - Saques
    - Transferências entre contas
    - Aplicação de juros em poupanças
- **📊 Extratos**: Visualização de extratos detalhados
- **🏢 Gestão do Banco**: Administração centralizada de todas as contas e clientes

## 🎮 Como Usar

Ao iniciar o sistema, você verá um menu com as seguintes opções:

### Menu Principal
```
=== Menu Banco Digital ===
1 - Criar Cliente
2 - Criar Conta
3 - Depositar
4 - Sacar
5 - Transferir
6 - Render Juros Poupança
7 - Imprimir Extratos
0 - Sair
```

### Fluxo de Operações

1. **Criar Cliente**: Informe o nome do novo cliente
2. **Criar Conta**: Selecione o cliente e o tipo de conta (corrente ou poupança)
3. **Operações**: Utilize os números das contas para realizar depósitos, saques e transferências
4. **Juros**: Aplicação automática de juros de 1% em contas poupança
5. **Extratos**: Visualize o saldo e informações de todas as contas

## 🏗️ Estrutura do Projeto

```
src/
├── main/
│   └── java/
│       └── Banco/
│           ├── Banco.java       # Classe principal do banco
│           ├── Cliente.java     # Representação dos clientes
│           ├── Conta.java       # Classe abstrata de contas
│           ├── ContaCorrente.java # Implementação de conta corrente
│           ├── ContaPoupanca.java # Implementação de conta poupança
│           └── IConta.java      # Interface das operações bancárias
└── Main.java                    # Classe principal com menu interativo
```

## 📝 Exemplo de Uso

```java
// Criando um banco
Banco meuBanco = new Banco("Digital Bank");

// Criando um cliente
Cliente joao = new Cliente("João Silva");
meuBanco.adicionarCliente(joao);

// Criando uma conta corrente
Conta cc = new ContaCorrente(joao);
meuBanco.adicionarConta(cc);

// Realizando operações
cc.depositar(1000);
cc.sacar(200);
cc.transferir(300, outraConta);

// Verificando extrato
cc.imprimirExtrato();
```

## 📄 Licença

Este projeto está sob a licença MIT. Veja o arquivo [LICENSE](LICENSE) para mais detalhes.

## 👨‍💻 Autor

Desenvolvido por [Thiago Carvalho Ferrer] - Entre em contato!

---

