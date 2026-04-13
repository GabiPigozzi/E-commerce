package br.com.ecommerce.Models;

public class Ecommerce {
    private double preco;
    private String nomeProduto;
    private String descricao;
    private String img;

    public Ecommerce(double preco, String nomeProduto, String descricao, String img) {
        this.preco = preco;
        this.nomeProduto = nomeProduto;
        this.descricao = descricao;
        this.img = img;
    }


    public double getPreco() {
        return preco;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getImg() {
        return img;
    }
}
