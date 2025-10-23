public class Monedero {
    private int cantidadIntroducida;

    public Monedero() {
        cantidadIntroducida = 0;
    }

    public boolean esPosibleSumistrar(int tipo) {
        return cantidadIntroducida > 0;
    }

    public void suministrar(int cantidad) {
        System.out.println("Suministrando cambio: " + cantidad + " pesos.");
    }

    public void devolverCantidadIntroducida() {
        System.out.println("Devolviendo " + cantidadIntroducida + " pesos.");
        cantidadIntroducida = 0;
    }

    public void introducirDinero(int cantidad) {
        cantidadIntroducida += cantidad;
        System.out.println("Has introducido: " + cantidad + " pesos.");
    }

    public int getCantidadIntroducida() {
        return cantidadIntroducida;
    }
}
