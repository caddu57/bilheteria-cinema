package entities;
import java.util.ArrayList;

public class Bilheteria {
    private int totalIngressos, totalInteira, totalMeia, totalPromocional, totalGratuito;
    private double totalArrecadado;

    private ArrayList<Venda> vendas = new ArrayList<>();

    public void registrarVenda(Venda v) {
        vendas.add(v);

        totalIngressos += v.getQuantidade();

        switch (v.getTipoAplicado()) {
            case "Inteira": totalInteira += v.getQuantidade();
                break;
            case "Meia": totalMeia += v.getQuantidade();
                break;
            case "Promocional": totalPromocional += v.getQuantidade();
                break;
            case "Gratuito": totalGratuito += v.getQuantidade();
                break;
        }

        totalArrecadado += v.getValorTotal();
    }

    public void exibirRelatorio() {
        System.out.println("===== RELATÓRIO =====");
        System.out.println("Total de ingressos vendidos: " + totalIngressos);
        System.out.println("Inteira: " + totalInteira);
        System.out.println("Meia: " + totalMeia);
        System.out.println("Promocional: " + totalPromocional);
        System.out.println("Gratuitos: " + totalGratuito);
        System.out.printf("Valor total arrecadado: R$ %.2f%n", totalArrecadado);

        System.out.println("===== VENDAS REGISTRADAS =====");
        int i = 1;
        for (Venda v : vendas) {
            System.out.printf("Cliente %d -> %d ingresso(s), Tipo: %s, Valor: R$ %.2f%n", i, v.getQuantidade(), v.getTipoAplicado(), v.getValorTotal());
            i++;
        }
    }

    public ArrayList<Venda> getVendas() {
        return vendas;
    }

}
