//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Esse é o Screen Match\n");
        System.out.println("Filme: Top Gun: Maverick");

        int anoDeLancamento = 2022;
        System.out.println("Ano de lançamento:" + anoDeLancamento);
        boolean incluidoNoPlano = true;

        double notaDoFilme = 8.1;

        double media = (9.8 + 6.3 + 8.0) / 3;
        System.out.println(media);
        String sinopse;
        sinopse = """
                Filme Top Gun
                Filme de aventura com galã dos anos 80
                Muito Bom!
                Ano de lançamento
                """ + anoDeLancamento;
        System.out.println(sinopse);

        int classificacao;
        classificacao = (int) (media / 2);
        System.out.println(classificacao);

        //Exercício para prática sobre Casting

        /*double precoOriginal = 20.50;
        double percentualDeDesconto =  20.5;

      double precoComDesconto = (precoOriginal / 100) * precoOriginal;

      int precocomDescontoInteiro = (int) precoComDesconto;

      String precos = """
              Preço com Desconto (Double): %.2f
              Preço com Desconto (Inteiro): %d
              """.formatted(precoComDesconto, precocomDescontoInteiro);

      System.out.println(precos); */



    }
}