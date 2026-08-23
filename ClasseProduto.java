public class ClasseProduto {
    private String nome;
    private double preco;
    private int qntEstoque;
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public double getPreco() {
        return preco;
    }
    public void setPreco(double preco) {
        this.preco = preco;
    }
    public int getQntEstoque() {
        return qntEstoque;
    }
    public void setQntEstoque(int qntEstoque) {
        this.qntEstoque = qntEstoque;
    }
    public ClasseEletronico(String nome, double preco, int qntEstoque) {
        this.nome = nome;
        this.preco = preco;
        this.qntEstoque = qntEstoque;
    }
    public void aplicarDesconto(double porcentagem){
        setPreco(getPreco() - ((getPreco() * porcentagem) / 100));
    }
    public void exibirDetalhes(){
        System.out.println("\n--- DETALHES ---\n");
        System.out.println("Nome: " + getNome());
        System.out.println("Preco: " + getPreco() + "R$");
    }
}
