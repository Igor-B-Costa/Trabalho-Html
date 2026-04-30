import java.util.Scanner;

 // exibe o menu e permite interação com o usuário.
 // controla as ações adicionar, remover, listar e converter valores. 

public class menu {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        cofrinho cofre = new cofrinho();
        int opcao;

        do {
            System.out.println("\n====== COFRINHO ======");
            System.out.println("1 - Adicionar moeda");
            System.out.println("2 - Remover moeda");
            System.out.println("3 - Listar moedas");
            System.out.println("4 - Total convertido para Real");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                	//adicionar 
                    System.out.println("Informe o tipo da moeda:");
                    System.out.println("1 - Real");
                    System.out.println("2 - Dólar");
                    System.out.println("3 - Euro");
                    int tipo = sc.nextInt();

                    System.out.print("Informe o valor: ");
                    double valor = sc.nextDouble();

                    moeda moedaInsert = null;

                    if (tipo == 1) moedaInsert = new real(valor);
                    else if (tipo == 2) moedaInsert = new dolar(valor);
                    else if (tipo == 3) moedaInsert = new euro(valor);
                    else {
                        System.out.println("Tipo inválido!");
                        break;
                    }

                    cofre.adicionar(moedaInsert);
                    break;

                case 2:
                	//remover
                    System.out.println("Informe o tipo da moeda para remover:");
                    System.out.println("1 - Real");
                    System.out.println("2 - Dólar");
                    System.out.println("3 - Euro");
                    int tipoRemove = sc.nextInt();

                    System.out.print("Informe o valor da moeda a remover: ");
                    double valorRemove = sc.nextDouble();

                    moeda removerMoeda = null;

                    for (moeda m : cofre.getMoedas()) {
                        // verifica tipo e valor
                        if ((tipoRemove == 1 && m instanceof real && m.valor == valorRemove) ||
                            (tipoRemove == 2 && m instanceof dolar && m.valor == valorRemove) ||
                            (tipoRemove == 3 && m instanceof euro && m.valor == valorRemove)) {

                            removerMoeda = m;
                            break;
                        }
                    }

                    if (removerMoeda != null) {
                        cofre.remover(removerMoeda);
                    } else {
                        System.out.println("Moeda não encontrada!");
                    }
                    break;


                case 3:
                	//listar moeda
                    cofre.listar();
                    break;

                case 4:
                	//converter
                    System.out.printf("Total convertendo para real: R$ %.2f\n", cofre.totalConvertido());
                    break;

                case 0:
                	//encerrar
                    System.out.println("Encerrando");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }
}
