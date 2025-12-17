package entidades;

public class Conta {

    private int numero;
    private double saldo;
    private Cliente cliente;

    public Conta(int numero, Cliente cliente) {
        this.numero = numero;
        this.saldo = 0.0;
        this.cliente = cliente;
    }
    public int getNumero() {
        return numero;
    }
    public double getSaldo() {
        return saldo;
    }
    public Cliente getCliente() {
        return cliente;
    }
    public void depositar(double valor) {
        if(valor >= 0) {
            this.saldo += valor;
        }
    }
    public boolean sacar(double valor) {
        if(valor > 0 && valor<= saldo){
            saldo -= valor;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "Conta n " + numero +
                "\nSaldo: R$ "  + saldo +
                "\n" + cliente;
    }
}
