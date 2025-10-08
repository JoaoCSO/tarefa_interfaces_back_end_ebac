package br.com.jcsilva;

public class Main {
    public static void main(String[] args) {
        PessoaFisica pf = new PessoaFisica("João Silva", "123.456.789-00");
        PessoaJuridica pj = new PessoaJuridica("Tech Solutions LTDA", "12.345.678/0001-99");

        pf.exibirInformacoes();
        pj.exibirInformacoes();
    }
}
