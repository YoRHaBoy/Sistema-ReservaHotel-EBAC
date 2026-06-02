import reservas.Reserva;

import java.util.Arrays;
import java.util.Scanner;

public class main {
    public void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Reserva[] reservas =  new Reserva[10];
        int contadorReserva = 0;
        int opcaoMenu = 0;

        System.out.println("Sistema de Reserva de Hotel");
        System.out.println();

        do {
            System.out.println("-----------------------------------------");
            System.out.println("Selecione a opcao desejada:\n1 - Nova Reserva\n2 - Listar Reservas\n3 - Buscar Reserva por nome do hospede\n4 - Listar Reservas ordenadamente por diarias\n5 - Sair");
            System.out.println("-----------------------------------------");
            opcaoMenu = sc.nextInt();


            switch (opcaoMenu) {
                //Realizar nova reserva (No maximo 10 reservas sao possiveis realizar)
                case 1:
                    System.out.println("-----------------------------------------");
                    System.out.println("Nova Reserva:\n");
                    if(contadorReserva < 10){
                        novaReserva(reservas, sc, contadorReserva);
                        contadorReserva++;
                    } else {
                        System.out.println("Limite de reservas alcancado!\nNao eh mais possivel realizar reservas...");
                        opcaoMenu = 5;
                    }
                    break;
                //Listagem de reservas
                case 2:
                    System.out.println("-----------------------------------------");
                    System.out.println("Listagem de Reservas:\n");
                    listarReservas(reservas);
                    break;
                //Busca de reserva por nome
                case 3:
                    System.out.println("-----------------------------------------");
                    System.out.println("Insira o nome do hospede que deseja buscar:");
                    String nomeBusca = sc.next();
                    buscarReserva(reservas, nomeBusca);
                    break;
                //Ordenacao decrescente de reservas por diarias
                case 4:
                    System.out.println("-----------------------------------------");
                    System.out.println("Reservas Ordenadas:\n:");
                    ordenarReserva(reservas);
                    break;
                //Encerramento do programa
                case 5:
                    System.out.println("-----------------------------------------");
                    System.out.println("Sistema encerrado!");
                    break;
                //Tratamento padrao
                default:
                    System.out.println("-----------------------------------------");
                    System.out.println("Opcao invalida!Insira a opcao corretamente");

            }
        } while (opcaoMenu != 5);

        sc.close();
    }

    //Metodo que realiza novas reservas
    public void novaReserva(Reserva[] reservas, Scanner sc, int contadorReserva){
        System.out.println("Digite o nome do hospede: ");
        String nomeHospede = sc.next();
        System.out.println("Digite o tipo de quarto (Standard, Deluxe ou Presidencial): ");
        String tipoQuarto = sc.next();
        System.out.println("Deseja informar a diaria e o valor da diaria? S/N");
        char respostaUsuario = sc.next().charAt(0);
        respostaUsuario = Character.toUpperCase(respostaUsuario);
        if(respostaUsuario == 'N'){
            System.out.println("Diaria e valores serao os padroes do sistema\n(Diaria: 1 e Valor: 500)");
            System.out.println("Deseja prosseguir com o Registro? S/N");
            respostaUsuario = sc.next().charAt(0);
            respostaUsuario = Character.toUpperCase(respostaUsuario);
            if (respostaUsuario == 'S'){
                reservas[contadorReserva] = new Reserva(nomeHospede, tipoQuarto);
                System.out.println("Reserva realizada com sucesso");
                return;
            }
            else if (respostaUsuario == 'N'){
                System.out.println("Reserva cancelada");
                return;
            }
        }
        System.out.println("Digite quantos dias o hospede reservara: ");
        int diarias = sc.nextInt();
        //Validacao de diarias
        if (diarias < 1){
            System.out.println("Erro! Diarias invalidas! Por favor, insira os dados novamente e um numero de diarias validas!");
            return;
        }
        System.out.println("Digite o valor da diaria:");
        double valorDiaria = sc.nextDouble();
        double valorTotal = valorDiaria * diarias;
        System.out.println("Valor Total: " + valorTotal);
        //Validacao de confirmacao para criacao da Reserva
        System.out.println("Deseja prosseguir com o Registro? S/N");
        respostaUsuario = sc.next().charAt(0);
        respostaUsuario = Character.toUpperCase(respostaUsuario);
        if (respostaUsuario == 'S'){
            reservas[contadorReserva] = new Reserva(nomeHospede, tipoQuarto, diarias, valorDiaria);
            System.out.println("Reserva realizada com sucesso");
        }
        else if (respostaUsuario == 'N'){
            System.out.println("Reserva cancelada");
        }
    }

    //Metodo para Listar reservas registradas (Ignorando as nulls)
    public void listarReservas(Reserva[] reservas){
        for(Reserva reserva : reservas){
            if (reserva != null){
                System.out.println(reserva);
            }
            else {
                System.out.println("Nenhuma outra Reserva encontrada!");
                break;
            }
        }
    }

    //Metodo para buscar reservas atraves do nome
    public void buscarReserva (Reserva[] reservas, String nomeBusca) {
        for(Reserva reserva : reservas){
            if (reserva != null){
                nomeBusca = nomeBusca.toLowerCase();
                String nomeReserva = reserva.getNomeHospede().toLowerCase();
                if (nomeReserva.equals(nomeBusca)){
                    System.out.println(reserva);
                }
            }
            else {
                System.out.println("Nenhuma outra Reserva encontrada!");
                break;
            }
        }
    }

    //Metodo para ordenar as reservas em ordem decrescente em relacao as diarias
    public void ordenarReserva(Reserva[] reservas){
        Arrays.sort(reservas, (r1, r2) -> {
            if (r1 == null && r2 == null) return 0;
            if (r1 == null) return 1;  // nulls vão para o final
            if (r2 == null) return -1;
            return Integer.compare(r2.getDiarias(), r1.getDiarias());
        });
        listarReservas(reservas);
    }
}
