public class ObjComidaRapida {
    private int IdPedido;
    private String Descripcion;
    private int Cantidad;
    private Double Precio;
    private Double TotalPagar;
    private int Estado;

    public ObjComidaRapida(int idPedido, String descripcion, int cantidad, Double precio, Double totalPagar, int estado) {
        IdPedido = idPedido;
        Descripcion = descripcion;
        Cantidad = cantidad;
        Precio = precio;
        TotalPagar = totalPagar;
        Estado = estado;
    }

    public ObjComidaRapida() {
    }

    public int getIdPedido() {
        return IdPedido;
    }

    public void setIdPedido(int idPedido) {
        IdPedido = idPedido;
    }

    public String getDescripcion() {
        return Descripcion;
    }

    public void setDescripcion(String descripcion) {
        Descripcion = descripcion;
    }

    public int getCantidad() {
        return Cantidad;
    }

    public void setCantidad(int cantidad) {
        Cantidad = cantidad;
    }

    public Double getPrecio() {
        return Precio;
    }

    public void setPrecio(Double precio) {
        Precio = precio;
    }

    public Double getTotalPagar() {
        return TotalPagar;
    }

    public void setTotalPagar(Double totalPagar) {
        TotalPagar = totalPagar;
    }

    public int getEstado() {
        return Estado;
    }

    public void setEstado(int estado) {
        Estado = estado;
    }
}
