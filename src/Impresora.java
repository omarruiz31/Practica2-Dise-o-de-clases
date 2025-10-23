public class Impresora {
    private boolean tieneTinta;
    private boolean tieneBilletesTipo;

    public Impresora(boolean tieneTinta, boolean tieneBilletesTipo) {
        this.tieneTinta = tieneTinta;
        this.tieneBilletesTipo = tieneBilletesTipo;
    }

    public boolean tieneTinta() {
        return tieneTinta;
    }

    public boolean tieneBilletes(int tipo) {
        return tieneBilletesTipo;
    }

    public void imprimirYExpulsarBillete(int tipo) {
        if (tieneTinta && tieneBilletesTipo) {
            System.out.println("Imprimiendo billete tipo " + tipo + "...");
            System.out.println("Billete expulsado correctamente.");
        } else {
            System.out.println("Error: falta tinta o billetes.");
        }
    }
}
