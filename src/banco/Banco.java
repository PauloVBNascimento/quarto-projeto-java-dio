package banco;

import clientes.Cliente;
import clientes.PessoaFisica;
import clientes.PessoaJuridica;
import contas.Conta;
import contas.ContaCorrente;
import contas.ContaPoupanca;

public class Banco {
    public static void main(String[] args) {
        
        Cliente cliente1 = new PessoaFisica("Paulo", "123");
        Cliente cliente2 = new PessoaJuridica("Paulo Tecnologia S.A.", "54321");

        Conta contacorrente1 = new ContaCorrente(cliente1);
        Conta contapoupanca1 = new ContaPoupanca(cliente1);
        cliente1.adicionarConta(contacorrente1);
        cliente2.adicionarConta(contapoupanca1);
        
        Conta contacorrente2 = new ContaCorrente(cliente2);
        cliente2.adicionarConta(contacorrente2);

        contacorrente1.depositar(200);
        contacorrente1.transferir(75, contapoupanca1);
        contacorrente1.transferir(15.50, contacorrente2);

        contacorrente2.depositar(25);

        for (Conta conta : cliente1.getContas()) {
            conta.imprimirExtrato();
        }

        for (Conta conta : cliente2.getContas()) {
            conta.imprimirExtrato();
        }
    }
}
