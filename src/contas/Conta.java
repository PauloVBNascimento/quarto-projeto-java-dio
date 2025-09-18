package contas;

import clientes.Cliente;

public class Conta {

    private String agencia;
    private String numero;
    private double saldo;
    private static int AGENCIA_PADRAO = 1;
    private static int SEQUENCIAL = 1;
    private Cliente cliente;

    public Conta(Cliente cliente) {
        this.agencia = String.valueOf(Conta.AGENCIA_PADRAO);
        this.numero = String.valueOf(SEQUENCIAL++);
        this.saldo = 0d;
        this.cliente = cliente;
    }

    public String getAgencia() {
        return agencia;
    }

    public String getNumero() {
        return numero;
    }

    public double getSaldo() {
        return saldo;
    }

    public static int getAGENCIA_PADRAO() {
        return AGENCIA_PADRAO;
    }

    public static int getSEQUENCIAL() {
        return SEQUENCIAL;
    }

    public Cliente getCliente() { 
        return cliente; 
    }

    public void setAgencia(String agencia) {
        this.agencia = agencia;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    protected String proximoNumero() {
        return String.valueOf(SEQUENCIAL++);
    }

    public void sacar(double valor) {
        saldo -= valor;
    }

    public void depositar(double valor) {
        saldo += valor;
    }

    public void transferir(double valor, Conta contaDestino) {
        this.sacar(valor);
        contaDestino.depositar(valor);
    }

    public void imprimirExtrato() {
        System.out.println(String.format("Cliente: %s", cliente.getNome())); 
        System.out.println(String.format("Agencia: %s", this.agencia));
        System.out.println(String.format("Numero: %s", this.numero));
        System.out.println(String.format("Saldo: %.2f", this.saldo));
    }

}
