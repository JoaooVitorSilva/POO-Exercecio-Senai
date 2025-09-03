package br.com.senai.entity;

public class Estoque {

    private Product product;

    public void setProduct() {
        product = new Product();
        product.nomeProduto = "Feijão";
        product.valor = 22.55;
     //   product.quantidade = 32;
    }

}
