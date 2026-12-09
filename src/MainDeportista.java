import java.util.Arrays;

public class MainDeportista {
    public static void main(String[] args) {
        // 1. Array de 3 futbolistas, ordenado
        Futbolista[] futbolistas = new Futbolista[3];
        futbolistas[0] = new Futbolista("Lucia", 12);
        futbolistas[1] = new Futbolista("Pablo", 5);
        futbolistas[2] = new Futbolista("Ana", 20);

        Arrays.sort(futbolistas);
        System.out.println(Arrays.toString(futbolistas));

        // 2. Array Exportable[] mezclado
        System.out.println("--- Exportable ---");
        Exportable[] exportables = new Exportable[2];
        exportables[0] = new Futbolista("Lucia", 12);
        exportables[1] = new Ciclista("Pablo", 250.0);

        for (Exportable e : exportables) {
            System.out.println(e.exportar());
        }
    }
}