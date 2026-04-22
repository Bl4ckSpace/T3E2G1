public class Tarjeta {
    private StringBuilder coordenadas;

    public Tarjeta(StringBuilder coordenadas) {
        this.coordenadas = coordenadas;
    }

    public StringBuilder getCoordenadas() {
        return coordenadas;
    }

    @Override
    public String toString() {
        return this.coordenadas.toString();
    }
}
