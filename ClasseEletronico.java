public class ClasseEletronico extends ClasseProduto {
    private int garantiaMes;
    public ClasseEletronico(String nome, double preco, int qntEstoque, int garantiaMeses) {
        super(nome, preco, qntEstoque);
        this.garantiaMeses = garantiaMeses;
    }
    public int getGarantiaMes() {
        return garantiaMes;
    }
    public void setGarantiaMes(int garantiaMes) {
        this.garantiaMes = garantiaMes;
    }
    @Override
    public void exibirDetalhes() {
        super.exibirDetalhes();
        System.out.println("Meses de garantia: " + getGarantiaMes());
    }
    @Override
    public void aplicarDesconto(double procentagem) {
        super.aplicarDesconto(procentagem);
    }
}