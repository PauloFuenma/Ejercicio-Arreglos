package producto_digital.interfas;

import producto_digital.negocio.ProductoDigital;

public class Mainproducto {
    public static void main(String[] args) {
        ProductoDigital[] productos = new ProductoDigital[3];
        productos[0] = new ProductoDigital("Curso Java", 25.50, 10);
        productos[1] = new ProductoDigital("Plantilla Web", 15.00, 8);
        productos[2] = new ProductoDigital("Mouse Game", 12.75, 20);

        productos[1].setPrecio(18.00);
        productos[2].setStock(15);

        for (int i = 0; i < productos.length; i++) {
            productos[i].motrarInfo();
        }

    }
}
