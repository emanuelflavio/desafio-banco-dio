package banco;

public class Main {

    public static void main(String[] args) {
        Cliente cliente = Cliente.builder().nome("Cliente").build();

        Conta corrente = new ContaCorrente(cliente);
        Conta poupanca = new ContaPoupanca(cliente);

        corrente.depositar(200.0);
        corrente.imprimirExtrato();
        poupanca.imprimirExtrato();
        corrente.transferir(200.0, poupanca);

        corrente.imprimirExtrato();
        poupanca.imprimirExtrato();
    }
}
