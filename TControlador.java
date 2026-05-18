import java.util.*;

public class TControlador {
    private final VistaConsola view;
    private final Random rng = new Random();

    public TControlador(VistaConsola view) {
        this.view = view;
    }

    public void run() {
        while (true) {
            String etapa = view.seleccionarEtapa();
            if (etapa == null) {
                view.mostrarMensaje("\n  ¡Hasta la próxima temporada!\n");
                break;
            }

            int numEquipos = TModelo.EQUIPOS_POR_ETAPA.get(etapa);
            List<String> equipos = view.leerEquipos(numEquipos, etapa);

            String error = TModelo.validarEquipos(equipos);
            if (error != null) {
                view.mostrarMensaje("\n  " + error + " Vuelve a intentarlo.\n");
                continue;
            }

            simularProgresion(equipos, etapa);

            if (view.preguntarRepetir("  ¿Deseas repetir todo el torneo con los mismos equipos?")) {
                simularProgresion(equipos, etapa);
            }
        }
    }

    private List<String> seleccionarGanadoresAleatorios(List<String[]> partidos) {
        List<String> ganadores = new ArrayList<>();
        for (String[] p : partidos) {
            ganadores.add(rng.nextBoolean() ? p[0] : p[1]);
        }
        return ganadores;
    }

    private List<String> obtenerEtapasEnOrden() {
        return new ArrayList<>(TModelo.EQUIPOS_POR_ETAPA.keySet());
    }

    private void simularProgresion(List<String> equiposIniciales, String etapaInicial) {
        List<String> etapas = obtenerEtapasEnOrden();
        int idx = etapas.indexOf(etapaInicial);
        if (idx == -1) return;

        List<String> equipos = new ArrayList<>(equiposIniciales);

        while (idx < etapas.size()) {
            String etapa = etapas.get(idx);
            view.mostrarMensaje("\n>>> ETAPA: " + etapa.toUpperCase());

            int esperado = TModelo.EQUIPOS_POR_ETAPA.get(etapa);
            if (equipos.size() != esperado) {
                view.mostrarMensaje(String.format("  Advertencia: se esperaban %d equipos para %s, pero hay %d.", esperado, etapa, equipos.size()));
                if (equipos.size() < esperado) {
                    view.mostrarMensaje("  No hay suficientes equipos para continuar esta etapa. Interrumpiendo.\n");
                    return;
                } else {
                    Collections.shuffle(equipos, rng);
                    equipos = new ArrayList<>(equipos.subList(0, esperado));
                }
            }

            List<String[]> partidos = TModelo.realizarSorteo(equipos);
            view.mostrarResultados(partidos, etapa);

            if (etapa.equals("final")) {
                String ganador = seleccionarGanadoresAleatorios(partidos).get(0);
                view.mostrarMensaje("  Campeón: " + ganador + "\n");
                break;
            }

            List<String> ganadores = seleccionarGanadoresAleatorios(partidos);
            view.mostrarMensaje("  Ganadores que avanzan a la siguiente etapa:");
            for (int i = 0; i < ganadores.size(); i++) {
                view.mostrarMensaje(String.format("    %2d. %s", i + 1, ganadores.get(i)));
            }

            equipos = ganadores;
            idx++;
        }
    }
}
