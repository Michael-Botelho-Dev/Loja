public class ProdutosLoja {

    String nome;

    double preco;

    int quantidade;

    public ProdutosLoja(String nome, double preco, int quantidade){
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public ProdutosLoja(){}
    public void exibirInformcoes(){
        System.out.println("Nome do produto: "+ nome);
        System.out.println("Preço R$"+ preco);
        System.out.println("Quantidade em estoque: "+ quantidade);
    }

    public void comprar(int quantidadeComprada){
        if(quantidadeComprada <= quantidade){
            quantidade -= quantidadeComprada;
            System.out.println("Compra realizada com sucesso! Quantidade restante : "+ quantidade);
        }else {
            System.out.println("Quantidade insuficiente em estoque!");
        }
    }

    public void adcionarEstoque(int quantidadeAdicional){
        quantidade += quantidadeAdicional;
        System.out.println("Quantidade adicionada ao estoque. Novo total: "+ quantidade);
    }

    public void aplicarDesconto(double percentualDesconto){
        double desconto = preco * (percentualDesconto / 100);
        preco -= desconto;
        System.out.println("Desconto aplicado! Novo preço: R$"+ preco);
    }

}
