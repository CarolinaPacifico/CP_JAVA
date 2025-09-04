package br.fiap;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class VendaDAO {
    private PreparedStatement ps;
    private ResultSet rs;
    private String sql;

    public void inserir(Venda venda) {
        sql = "insert into vendas values (?, ?, ?)";

        try(Connection connection = Conexao.conectar()){
            ps = connection.prepareStatement(sql);
            ps.setLong(1, venda.getId());
            ps.setString(2, venda.getVendedor());
            ps.setDouble(3, venda.getValor());
            ps.execute();
        }

        catch (SQLException e){
            System.out.println("Erro ao inserir no banco de dados: %s\n" + e);
        }
    }

    public List<Venda> listar(){
        List<Venda> lista = new ArrayList<>();
        sql = "select * from vendas";

        try(Connection connection = Conexao.conectar()){
            ps = connection.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()){
                Venda venda = new Venda();
                venda.setId(rs.getLong("id"));
                venda.setVendedor(rs.getString("vendedor"));
                venda.setValor(rs.getDouble("valor"));
                lista.add(venda);
            }
        }

        catch (SQLException e){
            System.out.println("Erro ao listar venda\n" + e);
        }

        return lista;
    }
}
