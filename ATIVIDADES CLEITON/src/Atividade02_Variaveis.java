public class Atividade02_Variaveis {
    public static void main(String[] args) {

        String nomePessoa = "Matheus";
        int idadePessoa = 23;
        double salarioPessoa = 3000;
        int qtdMeses = 10;
        int qtdProdutos = 5;

        // cálculo do salário anual bruto
        double salarioAnualbruto  = salarioPessoa * qtdMeses;
        //desconto fixo
        double desconto = 2.000;
        //cálculo do salário anual liquido
        double salarioAnualliquido = salarioAnualbruto - desconto;

        // Exibição das informações
        System.out.println("Nome: " + nomePessoa);
        System.out.println("Idade: " + idadePessoa + " anos");
        System.out.println("Salário Mensal: R$ " + salarioPessoa);
        System.out.println("Meses Trabalhados: " + qtdMeses);
        System.out.println("Salário Anual: R$ " + salarioAnualbruto);
        System.out.println("Quantidade de Produtos: " + qtdProdutos);
        System.out.println("Salário Anual Líquido: R$ " + salarioAnualliquido);

    }
}