import java.util.Scanner;

public class SorteoLiga {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        VistaConsola view = new VistaConsola(sc);
        TControlador controller = new TControlador(view);
        controller.run();
        sc.close();
    }
}
