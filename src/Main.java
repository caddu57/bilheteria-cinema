import java.util.Scanner;
import entities.Bilheteria;
import entities.Cliente;
import entities.Venda;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bilheteria bilheteria = new Bilheteria();

        String continuar = "";
        while(!continuar.equalsIgnoreCase("N")) {

            System.out.println("Digite o nome do cliente");
            String nome = sc.nextLine();

            int quantidade;
            while (true) {
                System.out.println("Digite a quantidade de ingressos:");
                quantidade = sc.nextInt();
                sc.nextLine();
                if (quantidade < 1) {
                    System.out.println("Quantidade invalida.");
                } else {
                    break;
                }
            }

            int tipo;
            while (true) {
                System.out.println("Digite o tipo de ingresso (1 = inteira, 2 = meia, 3 = promocional):");
                tipo = sc.nextInt();
                sc.nextLine();
                if (tipo == 1 || tipo == 2 || tipo == 3) {
                    break;
                } else {
                    System.out.println("valor invalido");
                }
            }

            int idade;
            while (true) {
                System.out.println("Digite a idade do cliente:");
                idade = sc.nextInt();
                sc.nextLine();
                if (idade >= 0 && idade < 120) {
                    break;
                } else {
                    System.out.println("Idade Invalida.");
                }
            }

            Cliente novoCliente = new Cliente(nome, idade, quantidade, tipo);
            Venda venda = new Venda(novoCliente.getQuantidadeDeIngressos(),
                    novoCliente.getTipoDeIngresso(),
                    novoCliente.getIdade());

            System.out.printf("Resumo da compra: %d ingresso(s), Tipo aplicado: %s, Valor total: R$ %.2f%n",
                    venda.getQuantidade(), venda.getTipoAplicado(), venda.getValorTotal());

            System.out.println("Método de pagamento? (1 = Dinheiro, 2 = Cartão)");
            int metodo;
            while (true) {
                metodo = sc.nextInt();
                sc.nextLine();
                if (metodo == 1 || metodo == 2) break;
                else System.out.println("Escolha inválida. Digite 1 ou 2.");
            }

            if (metodo == 1) {
                double pago;
                while (true) {
                    System.out.printf("Digite o valor pago em dinheiro: R$ ");
                    pago = sc.nextDouble();
                    sc.nextLine();
                    if (pago < venda.getValorTotal()) {
                        System.out.println("Valor insuficiente. Tente novamente.");
                    } else break;
                }
                double troco = pago - venda.getValorTotal();
                System.out.printf("Troco: R$ %.2f%n", troco);
            } else {
                System.out.println("Pagamento com cartão confirmado.");
            }

            bilheteria.registrarVenda(venda);

            System.out.println("Atender próximo cliente? (S/N).");
            continuar = sc.nextLine();
        }
        bilheteria.exibirRelatorio();
        sc.close();
    }
}
