package SensorTemperatura.interfas;

import SensorTemperatura.negocio.SensorTemperatura;

public class Mainsensor {
    public static void main(String[] args) {
        SensorTemperatura[] sensores = new SensorTemperatura[3];
        sensores[0] = new SensorTemperatura("5001", 25.5, "°C");
        sensores[1] = new SensorTemperatura("S002", 30.2, "°C");
        sensores[2] = new SensorTemperatura("S002", 18.9, "°C");
        for (int i = 0; i < sensores.length; i++) {
            sensores[i].mostrarLectura();
        }
    }
}
