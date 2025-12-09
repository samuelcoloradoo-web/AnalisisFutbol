public class Partido {
    // Atributos para guardar la info de cada fila
    String equipoLocal;
    String equipoVisitante;
    int golesLocal;
    int golesVisitante;

    // Constructor para crear los objetos
    public Partido(String local, String visitante, int gLocal, int gVisitante) {
        this.equipoLocal = local;
        this.equipoVisitante = visitante;
        this.golesLocal = gLocal;
        this.golesVisitante = gVisitante;
    }
}