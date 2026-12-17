package ec.edu.espe.pedidos.model;

public class Pedido {

    private final Long id;
    private final String cliente;
    private final double total;
    private final String estado;

    public Pedido(Long id, String cliente, double total, String estado) {
        this.id = id;
        this.cliente = cliente;
        this.total = total;
        this.estado = estado;
    }

    public Long getId() {
        return id;
    }

    public String getCliente() {
        return cliente;
    }

    public double getTotal() {
        return total;
    }

    public String getEstado() {
        return estado;
    }
}