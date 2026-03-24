package oo.composicao.Desafio;

public class SistemaDeCompras {
    public static void main(String[] args) {
        Cliente cliente1 = new Cliente("Lucas");
        Compra c1 = new Compra();
        c1.adicionarItem("Caneta",20,100);
        cliente1.adicionarCompra(c1);

        Cliente cliente2 = new Cliente("Ronaldo");
        Compra c2 = new Compra();
        c2.adicionarItem("lapis",29.90,50);
        cliente2.adicionarCompra(c2);

        System.out.println("O cliente(a) "+ cliente1.nomeDoCliente+ " gastou "+ cliente1.getValorTotal() +" R$ na nossa loja! ");
        System.out.println("O cliente(a) "+ cliente2.nomeDoCliente+ " gastou "+ cliente2.getValorTotal() +" R$ na nossa loja! ");
    }
}