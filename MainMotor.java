package motor_electrico.interfas;

import motor_electrico.negocio.Motor;

public class MainMotor {
    public static void main(String[] args) {
        Motor[] motores = new Motor[2];
        motores[0] = new Motor();
        motores[1] = new Motor();

        motores[0].encender();
        motores[0].setVelocidad(80);
        motores[1].encender();
        motores[1].setVelocidad(50);
        motores[1].apagar();

        for (int i = 0; i< motores.length; i++){
            System.out.println("Motor" + (i +1));
            motores[i].mostrarEstado();
        }
    }
}
