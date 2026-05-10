package cliente_descuento.interfaz;

import cliente_descuento.negocio.Cliente;

public class MainDescuento {
    public static void main(String[] args) {
        Cliente[] clientes = new Cliente[3];
        clientes[0] = new Cliente("Carlos","premium",200);
        clientes[1] = new Cliente("Ana","estandar",150);
        clientes[2] = new Cliente("Juan","premium",300);

        clientes[1].setTotalCompra(180);

        for (int i = 0; i < clientes.length; i++) {
            clientes[i].mostrarResumen();
        }
    }
}
