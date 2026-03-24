package oo.composicao.Desafio;


import java.util.ArrayList;
import java.util.List;

public class Cliente {
    String nomeDoCliente;
    List<Compra> compras = new ArrayList<>();

    Cliente (String nomeDoCliente){
        this.nomeDoCliente = nomeDoCliente;
    }
    void adicionarCompra(Compra compra){
        this.compras.add(compra);
    }

    double getValorTotal(){
        double total = 0;
        for(Compra compra : compras){
            total += compra.getValorTotal()  ;
        }
        return total;
    }

}
