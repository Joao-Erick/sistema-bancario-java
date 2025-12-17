package repositorio;

import entidades.Cliente;

import java.util.ArrayList;

public class ClienteRepositorio {

    private ArrayList<Cliente> clientes;
    public ClienteRepositorio() {
        clientes = new ArrayList<Cliente>();
    }
    public void adicionarCliente(Cliente cliente) {
        clientes.add(cliente);
    }
    public Cliente buscarClientePorCPF(String cpf) {
        for (Cliente cliente : clientes) {
            if (cliente.getCpf().equals(cpf)) {
                return cliente;
            }
        }
        return null;
    }

    public Cliente buscarClientePorNome(String nome) {
        for (Cliente cliente : clientes) {
            if (cliente.getNome().equals(nome)) {
                return cliente;
            }
        }
        return null;
    }

    public ArrayList<Cliente> listaTodos(){
        return clientes;
    }

}
