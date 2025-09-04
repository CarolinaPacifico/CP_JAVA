package br.fiap;

import java.util.List;
import br.fiap.Venda;
import br.fiap.VendaDAO;

public class Main {
    public static void main(String[] args) {
        // Inserir
        VendaDAO dao = new VendaDAO();

        Venda v1 = new Venda();
        v1.setId(1L);
        v1.setVendedor("Patricia");
        v1.setValor(50.0);

        Venda v2 = new Venda();
        v2.setId(2L);
        v2.setVendedor("Selmini");
        v2.setValor(60.0);

        Venda v3 = new Venda();
        v3.setId(3L);
        v3.setVendedor("Mauro");
        v3.setValor(20.0);

        dao.inserir(v1);
        dao.inserir(v2);
        dao.inserir(v3);

        //Listar
        List<Venda> lista = dao.listar();
        for (Venda v : lista) {
            System.out.println(v.getVendedor());
        }

        // (3) Valor total das vendas
        double total = 0;
        for (Venda v : lista) {
            total += v.getValor();
        }
        System.out.println("\nValor total das vendas: " + total);


        // (4) Maior venda
        double maiorVenda = 0;
        for (Venda v : lista) {
            if (v.getValor() > maiorVenda) {
                maiorVenda = v.getValor();
            }
        }

        System.out.println("\nMaior venda: " + maiorVenda);
        System.out.println("Vendedor(es) que realizaram a maior venda:");
        for (Venda v : lista) {
            if (v.getValor() == maiorVenda) {
                System.out.println(v.getVendedor());
            }
        }
    }

}
