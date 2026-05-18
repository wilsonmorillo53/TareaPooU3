import java.util.*;

public class VistaConsola {
    private final Scanner sc;

    public VistaConsola(Scanner sc) {
        this.sc = sc;
    }

    public String seleccionarEtapa() {
        System.out.println("\n" + TModelo.SEPARADOR);
        System.out.println("      SORTEO DE LIGA PROFESIONAL DE FÚTBOL");
        System.out.println(TModelo.SEPARADOR);
        System.out.println("  Selecciona la etapa del torneo:\n");
        System.out.println("    1. Octavos de Final   (16 equipos · 8 partidos)");
        System.out.println("    2. Cuartos de Final   ( 8 equipos · 4 partidos)");
        System.out.println("    3. Semifinales        ( 4 equipos · 2 partidos)");
        System.out.println("    4. Final              ( 2 equipos · 1 partido )");
        System.out.println("    0. Salir");
        System.out.println(TModelo.SEPARADOR);
        System.out.print("  Opción :");

        while (true) {
            String linea = sc.nextLine().trim();
            switch (linea) {
                case "1": return "octavos";
                case "2": return "cuartos";
                case "3": return "semifinal";
                case "4": return "final";
                case "0": return null;
                default:
                    System.out.print("  Opción no válida. Elige 0-4 :");
            }
        }
    }

    public List<String> leerEquipos(int n, String etapa) {
        System.out.println("\n  Ingresa los " + n + " equipos para los " + etapa + ":");
        System.out.println("  (Escribe el nombre y presiona Enter)\n");

        List<String> equipos = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            System.out.printf("  Equipo %2d :", i + 1);
            String nombre = sc.nextLine().trim();
            while (nombre.isEmpty()) {
                System.out.print("  El nombre no puede estar vacío. Intenta de nuevo :");
                nombre = sc.nextLine().trim();
            }
            equipos.add(nombre);
        }
        return equipos;
    }

    public void mostrarResultados(List<String[]> partidos, String etapa) {
        System.out.println("\n" + TModelo.SEPARADOR);
        System.out.printf("  RESULTADO DEL SORTEO %s%n", etapa.toUpperCase());
        System.out.println(TModelo.SEPARADOR);
        System.out.printf("  %-4s  %-22s  %-4s  %-22s%n", "#", "LOCAL", "VS", "VISITANTE");
        System.out.println("  " + "─".repeat(57));

        for (int i = 0; i < partidos.size(); i++) {
            String[] p = partidos.get(i);
            System.out.printf("  %-4d  %-22s  %-4s  %-22s%n", i + 1, p[0], "vs", p[1]);
        }

        System.out.println(TModelo.SEPARADOR);
        System.out.printf("  Total de partidos: %d%n", partidos.size());
        System.out.println(TModelo.SEPARADOR + "\n");
    }

    public boolean preguntarRepetir(String mensaje) {
        System.out.print(mensaje + " (s/n) : ");
        return sc.nextLine().trim().equalsIgnoreCase("s");
    }

    public void mostrarMensaje(String msg) {
        System.out.println(msg);
    }
}
