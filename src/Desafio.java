import java.util.Scanner;

public class Desafio {

    public static void main(String[] args) {
        String nome = "Jaqueline Oliveira";
        String tipodeConta = "Corrente";
        double saldoInicial = 2500.00;
        int opcao = 0;

        Scanner leitura = new Scanner(System.in);

        String informacoes = """
                
                *********************************************
                
                Dados Iniciais do Cliente
                
                Nome: %s
                Tipo de Conta: %s
                Saldo Inicial: %.2f
                
                *********************************************
                
                """.formatted(nome, tipodeConta, saldoInicial);

        System.out.println(informacoes);



        String operacoes = """
                
                Operações
                
                1 - Consultar saldos
                2 - Receber valor
                3 - Transferir valor
                4 - Sair
                
                Digite a opção desejada:
                """;



        while (opcao != 4) {

            System.out.println(operacoes);
            opcao = leitura.nextInt();

    switch (opcao){

            case 1:
                System.out.println("O valor do saldo atual é: " + saldoInicial);
                break;

            case 2:
                System.out.println("Informe o valor a ser adicionado na conta: ");
                double valoraserAdd = leitura.nextDouble();
                saldoInicial += valoraserAdd;
                System.out.printf("O Valor adicionado com sucesso, foi de %.2f, sendo o novo saldo na conta no valor de %.2f",
                        valoraserAdd, saldoInicial);
                break;

            case 3:
                System.out.println("Informe o valor a ser transferido da conta: ");
                double valorTransferencia = leitura.nextDouble();
                if (valorTransferencia <= saldoInicial) {
                    saldoInicial -= valorTransferencia;
                    System.out.printf("O valor da Transferência concluida com sucesso, foi " +
                                    "retirado da conta de %s no valor de %.2f, restando na conta o valor de %.2f.%n",
                            nome, valorTransferencia, saldoInicial);

                } else {
                    System.out.println("Valor acima do saldo, inicie o tranferência novamente!");
                }

                break;


            }

        }
        System.out.println("Obrigado por usar o sistema!!");

    }
}
