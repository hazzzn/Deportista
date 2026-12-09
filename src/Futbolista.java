public class Futbolista extends Deportista implements Comparable<Futbolista>, Exportable {
    private int goles;

    public Futbolista(String nombre, int goles) {
        super(nombre);
        if (goles < 0) {
            throw new IllegalArgumentException("Los goles no pueden ser negativos");
        }
        this.goles = goles;
    }

    @Override
    public double calcularPuntuacion() {
        return goles * 3;
    }

    // Ordena de más a menos goles
    @Override
    public int compareTo(Futbolista otro) {
        return Integer.compare(otro.goles, this.goles);
    }

    @Override
    public String exportar() {
        return nombre + ";" + calcularPuntuacion();
    }

    @Override
    public String toString() {
        return "Futbolista " + nombre + " - " + goles + " goles - Puntuación: " + calcularPuntuacion();
    }
}

