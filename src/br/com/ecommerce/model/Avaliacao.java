package br.com.ecommerce.model;

public class Avaliacao {
    public int getIdLoja() {
        return idLoja;
    }

    public void setIdLoja(int idLoja) {
        this.idLoja = idLoja;
    }

    public int getIdProduto() {
        return idProduto;
    }

    public void setIdProduto(int idProduto) {
        this.idProduto = idProduto;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public int getAvaliacaoLoja() {
        return avaliacaoLoja;
    }

    public void setAvaliacaoLoja(int avaliacaoLoja) {
        this.avaliacaoLoja = avaliacaoLoja;
    }

    public int getAvaliacaoProduto() {
        return avaliacaoProduto;
    }

    public void setAvaliacaoProduto(int avaliacaoProduto) {
        this.avaliacaoProduto = avaliacaoProduto;
    }

    public Avaliacao(int idProduto, int idLoja, int idCliente, int avaliacaoLoja, int avaliacaoProduto) {
        this.idProduto = idProduto;
        this.idLoja = idLoja;
        this.idCliente = idCliente;
        this.avaliacaoLoja = avaliacaoLoja;
        this.avaliacaoProduto = avaliacaoProduto;
    }

    public Avaliacao() {
    }

    private int idLoja;
    private int idProduto;
    private int idCliente;
    private int avaliacaoLoja;
    private int avaliacaoProduto;

}
