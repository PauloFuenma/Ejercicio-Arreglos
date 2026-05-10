package motor_electrico.negocio;

public class Motor {
    private boolean enecendido;
    private int velocidad;
    public Motor() {
        enecendido = false;
        velocidad = 0;
    }

    public boolean getEnecendido() {
        return enecendido;
    }

    public void setEnecendido(boolean enecendido) {
        this.enecendido = enecendido;
    }

    public int getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(int velocidad) {
        if (velocidad >= 0 && velocidad <= 100) {
            this.velocidad = velocidad;
        }  else {
            System.err.println("Velocidad invalido debe estar entre 0 e 100");
        }
    }
    public void encender() {
        setEnecendido(true);
    }
    public void apagar() {
        setEnecendido(false);
        setVelocidad(0);
    }
    public void mostrarEstado() {
        System.out.println("Mostrar encendido" + getEnecendido());
        System.out.println("Mostrar velocidad" + getVelocidad());
    }
}
