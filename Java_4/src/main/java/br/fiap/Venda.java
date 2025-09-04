package br.fiap;

public class Venda {
    private Long id;
    private String vendedor;
    private Double valor;

//    public Venda(Long id, String vendedor, Double valor) {
//        this.id = id;
//        this.vendedor = vendedor;
//        this.valor = valor;
//    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getVendedor() {
        return vendedor;
    }

    public void setVendedor(String vendedor) {
        this.vendedor = vendedor;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }
}
