public class Billete {
    private int tipo;
    private String nombre;
    private double precio;

    public Billete(int tipo, String nombre, double precio) {
        this.tipo = tipo;
        this.nombre = nombre;
        this.precio = precio;
    }

    public int getTipo() {
        return tipo;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    @Override
    public String toString() {
        return "Billete tipo " + tipo + ": " + nombre + " - $" + precio;
    }
}
