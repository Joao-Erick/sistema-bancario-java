package repositorio;

import entidades.Conta;

import java.util.ArrayList;

public class ContaRepositorio {

    private ArrayList<Conta> contas;

    public ContaRepositorio() {
        contas = new ArrayList<Conta>();
    }
    public void adicionar(Conta conta) {
        contas.add(conta);
    }
    public Conta buscarPorNumero(int numero) {
        for (Conta conta : contas) {
            if (conta.getNumero() == numero) {
                return conta;
            }
        }
        return null;
    }
    public void remover(Conta conta) {
        contas.remove(conta);
    }
    public ArrayList<Conta> listarTodas() {
        return contas;
    }

}
