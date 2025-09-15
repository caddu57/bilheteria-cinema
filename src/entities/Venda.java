package entities;

public class Venda {
    private int quantidade, tipoEscolhido, idadeCliente;
    private double valorTotal;
    private String tipoAplicado;
    private static final double PRECO_BASE = 30.0;

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = (quantidade < 1) ? 1 : quantidade;
    }

    public int getTipoEscolhido() {
        return tipoEscolhido;
    }

    public void setTipoEscolhido(int tipoEscolhido) {
        this.tipoEscolhido = (tipoEscolhido < 1 || tipoEscolhido > 3) ? 1 : tipoEscolhido;
    }

    public int getIdadeCliente() {
        return idadeCliente;
    }

    public void setIdadeCliente(int idadeCliente) {
        this.idadeCliente = (idadeCliente < 0 || idadeCliente > 120) ? 1 : idadeCliente;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public String getTipoAplicado() {
        return tipoAplicado;
    }

    public boolean isGratuito() {
        return tipoAplicado.equals("Gratuito");
    }

    public Venda(int quantidade, int tipoEscolhido, int idade) {
        setQuantidade(quantidade);
        setTipoEscolhido(tipoEscolhido);
        setIdadeCliente(idade);
        calcularValor();
    }

    private void calcularValor() {
        double precoUnitario = 0.0;

        if (idadeCliente < 5) {
            precoUnitario = 0.0;
            tipoAplicado = "Gratuito";
        }
        else {
            switch (tipoEscolhido) {
                case 1: precoUnitario = PRECO_BASE;
                    tipoAplicado = "Inteira";
                    break;
                case 2: precoUnitario = PRECO_BASE * 0.5;
                    tipoAplicado = "Meia";
                    break;
                case 3: precoUnitario = PRECO_BASE * 0.7;
                    tipoAplicado = "Promocional";
                    break;
            }
        }

        valorTotal = precoUnitario * quantidade;
    }


}
