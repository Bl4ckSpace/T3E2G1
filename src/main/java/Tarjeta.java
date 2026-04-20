public class Tarjeta {
    private String idTarjeta;
    private String coordenada1;
    private String coordenada2;
    private String coordenada3;

    public Tarjeta(String idTarjeta, String coordenada1, String coordenada2, String coordenada3) {
        this.idTarjeta = idTarjeta;
        this.coordenada1 = coordenada1;
        this.coordenada2 = coordenada2;
        this.coordenada3 = coordenada3;
    }

    public String getIdTarjeta() {
        return idTarjeta;
    }

    public String getCoordenada1() {
        return coordenada1;
    }

    public String getCoordenada2() {
        return coordenada2;
    }

    public String getCoordenada3() {
        return coordenada3;
    }

    @Override
    public int hashCode() {
        return idTarjeta.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || this.getClass() != obj.getClass()) return false;

        return this.idTarjeta.equals(((Tarjeta) obj).idTarjeta);
    }

    @Override
    public String toString() {
        return this.idTarjeta+"      "+this.coordenada1+"    "+this.coordenada2+"    "+this.coordenada3;
    }
}
