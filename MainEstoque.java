import java.util.Scanner;

public class MainEstoque {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        ClasseProduto[] produto = new ClasseProduto[2];
        for(int i = 0; i < 2; i++){
            System.out.println("--- Cadastro de produtos ---");
            System.out.print("Nome produto: ");
            String nome = leitor.nextLine();
            System.out.print("Preco produto: ");
            double preco = leitor.nextDouble();
            System.out.print("Quantidade no estoque: ");
            int qntEstoque = leitor.nextInt();
            System.out.print("Seu produto e um eletronico [sim/nao]? ");
            String opcao = leitor.next();
            if(opcao.equalsIgnoreCase("sim")){
                System.out.print("Meses de garantia: ");
                int mesesGarantia = leitor.nextInt();
                System.out.print("Procentagem do desconto: ");
                int procentagem = leitor.nextInt();
                produto[i] = new ClasseEletronico(nome, preco, qntEstoque, mesesGarantia);
                produto[i].aplicarDesconto(procentagem);
            }else{
                System.out.print("Procentagem do desconto: ");
                int procentagem = leitor.nextInt();
                produto[i] = new ClasseProduto(nome, preco, qntEstoque, procentagem);
                produto[i].aplicarDesconto(procentagem);
            }
            leitor.nextLine();
        }
        for (ClasseProduto p : produto) {
            p.exibirDetalhes();
        }
    }
}