import java.util.ArrayList;
import java.util.Scanner;

public class MaquinaExpendedora {
    private Impresora impresora;
    private Monedero monedero;
    private ArrayList<Billete> billetes;

    public MaquinaExpendedora() {
        impresora = new Impresora(true, true);
        monedero = new Monedero();
        billetes = new ArrayList<>();

        billetes.add(new Billete(1, "Viaje sencillo", 10));
        billetes.add(new Billete(2, "Viaje redondo", 18));
        billetes.add(new Billete(3, "Día completo", 30));
    }

    public void iniciar() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Bienvenido a la máquina expendedora de boletos del metro\n");

        for (Billete b : billetes) {
            System.out.println(b);
        }

        System.out.print("\nSeleccione el tipo de billete: ");
        int tipo = sc.nextInt();

        Billete elegido = null;
        for (Billete b : billetes) {
            if (b.getTipo() == tipo) {
                elegido = b;
                break;
            }
        }

        if (elegido == null) {
            System.out.println("Tipo de billete inválido.");
            return;
        }

        System.out.println("Debe pagar $" + elegido.getPrecio());
        System.out.print("Ingrese su dinero: ");
        int dinero = sc.nextInt();
        monedero.introducirDinero(dinero);

        if (dinero >= elegido.getPrecio()) {
            impresora.imprimirYExpulsarBillete(tipo);
            int cambio = (int)(dinero - elegido.getPrecio());
            if (cambio > 0) monedero.suministrar(cambio);
        } else {
            System.out.println("Dinero insuficiente. Se devuelve el dinero.");
            monedero.devolverCantidadIntroducida();
        }
    }
}
