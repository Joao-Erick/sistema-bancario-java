package main;

import entidades.Cliente;
import entidades.Conta;
import entidades.Endereco;
import repositorio.ClienteRepositorio;
import repositorio.ContaRepositorio;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ClienteRepositorio clienteRepositorio = new ClienteRepositorio();
        ContaRepositorio contaRepositorio = new ContaRepositorio();

        int opcao;

        do{
            System.out.println("\n===== Sistema Bancario=====");
            System.out.println("1 - Cadastrar Cliente");
            System.out.println("2 - Criar Conta");
            System.out.println("3 - Depositar");
            System.out.println("4 - Sacar");
            System.out.println("5 - Listar Contas");
            System.out.println("6 - Sair");
            opcao = sc.nextInt();
            sc.nextLine();
            switch (opcao) {
                case 1:
                    System.out.print("Digite o nome do cliente: ");
                    String nome = sc.nextLine();

                    System.out.print("Digite o CPF do cliente: ");
                    String cpf = sc.nextLine();

                    System.out.print("Rua: ");
                    String rua = sc.nextLine();

                    System.out.print("Numero: ");
                    String numero = sc.nextLine();

                    System.out.print("Complemento: ");
                    String complemento = sc.nextLine();

                    System.out.print("Cidade: ");
                    String cidade = sc.nextLine();

                    System.out.print("CEP: ");
                    String cep = sc.nextLine();

                    Endereco endereco = new Endereco(rua, numero, complemento, cidade, cep);
                    Cliente cliente = new Cliente(nome, cpf, endereco);

                    clienteRepositorio.adicionarCliente(cliente);
                    System.out.println("Cliente cadastrado com sucesso!");
                    break;

                case 2:
                    System.out.print("CPF do cliente: ");
                    cpf = sc.nextLine();

                    Cliente c = clienteRepositorio.buscarClientePorCPF(cpf);

                    if(c == null){
                        System.out.println("Cliente nao encontrado!");
                    } else {
                        System.out.print("Numero da conta: ");
                        int numeroConta = sc.nextInt();
                        sc.nextLine();
                        Conta conta = new Conta(numeroConta, c);
                        contaRepositorio.adicionar(conta);

                        System.out.println("Conta adicionado com sucesso!");
                    }
                    break;

                case 3:
                    System.out.print("Numero da conta: ");
                    int numConta = sc.nextInt();

                    Conta contaDep = contaRepositorio.buscarPorNumero(numConta);

                    if(contaDep == null){
                        System.out.println("Conta nao encontrada!");
                    } else  {
                        System.out.print("Valor do deposito: ");
                        double deposito = sc.nextDouble();
                        contaDep.depositar(deposito);
                        System.out.println("Conta depositado com sucesso!");
                    }
                    break;

                case 4:
                    System.out.print("Numero da conta: ");
                    int numSaque = sc.nextInt();

                    Conta contaSaque = contaRepositorio.buscarPorNumero(numSaque);
                    if(contaSaque == null){
                        System.out.println("Conta nao encontrada!");
                    } else {
                        System.out.println("Valor do Saque: ");
                        double saque = sc.nextDouble();

                        if(contaSaque.sacar(saque)){
                            System.out.println("Saque realizado com sucesso!");
                        } else {
                            System.out.println("Saque insuficiente!");
                        }
                    }
                    break;

                case 5:
                    System.out.println("\n--- Contas Cadastradas ---");
                    for(Conta conta : contaRepositorio.listarTodas()){
                        System.out.println(conta);
                        System.out.println("--------------------");
                    }
                    break;

                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;

                default:
                    System.out.println("Opcao invalida");
            }
        } while (opcao != 0);

        sc.close();

    }
}
