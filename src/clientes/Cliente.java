package clientes;

import java.util.ArrayList;
import java.util.List;

import contas.Conta;

public abstract class Cliente {
    private String nome;
    private String documento;
    private List<Conta> contas = new ArrayList<>();

    public Cliente(String nome, String documento) {
        this.nome = nome;
        this.documento = documento;
    }

    public String getNome() { 
        return nome; 
    }

    public String getDocumento() { 
        return documento; 
    }

    public List<Conta> getContas() {
        return contas;
    }

    public void adicionarConta(Conta conta) {
        contas.add(conta);
    }
}
