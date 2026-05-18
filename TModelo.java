import java.util.*;

public class TModelo {

    public static final Map<String, Integer> EQUIPOS_POR_ETAPA = new LinkedHashMap<>();
    static {
        EQUIPOS_POR_ETAPA.put("octavos",   16);
        EQUIPOS_POR_ETAPA.put("cuartos",    8);
        EQUIPOS_POR_ETAPA.put("semifinal",  4);
        EQUIPOS_POR_ETAPA.put("final",      2);
    }

    public static final String SEPARADOR =
        "═══════════════════════════════════════════════════════════";

    // Mezcla recursiva (Fisher-Yates)
    public static void shuffleRecursivo(String[] arr, int i, Random rng) {
        if (i <= 0) return;
        int j = rng.nextInt(i + 1);
        String temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
        shuffleRecursivo(arr, i - 1, rng);
    }

    // Emparejamiento recursivo
    public static List<String[]> formarParejasRecursivo(List<String> equipos, List<String[]> partidos) {
        if (equipos.isEmpty()) return partidos;
        String local = equipos.get(0);
        String visitante = equipos.get(1);
        partidos.add(new String[]{ local, visitante });
        return formarParejasRecursivo(equipos.subList(2, equipos.size()), partidos);
    }

    // Realizar sorteo
    public static List<String[]> realizarSorteo(List<String> equipos) {
        String[] arr = equipos.toArray(new String[0]);
        shuffleRecursivo(arr, arr.length - 1, new Random());
        return formarParejasRecursivo(new ArrayList<>(Arrays.asList(arr)), new ArrayList<>());
    }

    // Validación simple de nombres
    public static String validarEquipos(List<String> equipos) {
        Set<String> vistos = new HashSet<>();
        for (String e : equipos) {
            if (e == null || e.isBlank())
                return "ERROR: Hay un nombre de equipo vacío.";
            String normalizado = e.trim().toLowerCase();
            if (!vistos.add(normalizado))
                return "ERROR: El equipo \"" + e.trim() + "\" está duplicado.";
        }
        return null;
    }
}
