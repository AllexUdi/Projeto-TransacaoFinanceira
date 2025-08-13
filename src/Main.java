public class Main {
    public static void main(String[] args) {
        // Criando duas contas para teste
        Conta conta1 = new Conta("João", 1000.0);
        Conta conta2 = new Conta("Maria", 500.0);

        // Exibindo saldos iniciais
        System.out.println("Saldo inicial de " + conta1.getTitular() + ": R$" + conta1.getSaldo());
        System.out.println("Saldo inicial de " + conta2.getTitular() + ": R$" + conta2.getSaldo());

        System.out.println("\n--- Operações ---");

        // Operações financeiras
        conta1.depositar(200);           // Depósito
        conta1.sacar(150);               // Saque
        conta1.transferir(conta2, 300);  // Transferência

        // Exibindo saldos finais
        System.out.println("\n--- Saldos Finais ---");
        System.out.println(conta1.getTitular() + ": R$" + conta1.getSaldo());
        System.out.println(conta2.getTitular() + ": R$" + conta2.getSaldo());
    }
}
