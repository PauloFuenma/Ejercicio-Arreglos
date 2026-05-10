package cliente_descuento.negocio;

public class Cliente {
    private String nombre;
    private String tipoCliente;
    private double totalCompra;

    public Cliente(String nombre, String tipoCliente, double totalCliente) {
        this.nombre = nombre;
        this.tipoCliente = tipoCliente;
        this.totalCompra = totalCliente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipoCliente() {
        return tipoCliente;
    }

    public void setTipoCliente(String tipoCliente) {
        this.tipoCliente = tipoCliente;
    }

    public double getTotalCompra() {
        return totalCompra;
    }

    public void setTotalCompra(double totalCompra) {
        if (totalCompra > 0) {
            this.totalCompra = totalCompra;
        } else {
            System.out.println("El total compra no puede ser negativa");
        }
    }
    public double calcularDescuento() {
        if (getTipoCliente().equalsIgnoreCase("premium")) {
            return getTotalCompra() * 0.20;
        } else {
            return getTotalCompra() * 0.10;
        }
    }
    public void mostrarResumen() {
        double descuento = calcularDescuento();
        double totalFinal = getTotalCompra() - descuento;

        System.out.println("Cliente: " + getNombre());
        System.out.println("Tipo de cliente: " + getTipoCliente());
        System.out.println("Total de compras: " + getTotalCompra());
        System.out.println("Descuento: " + descuento);
        System.out.println("Total Final: " + totalFinal);
    }
}
