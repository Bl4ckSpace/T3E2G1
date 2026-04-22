import java.io.File;

public class Principal {
    public static void main(String[] args) {
        GestionTarjetas gestionTarjetas = new GestionTarjetas();
        try {
            gestionTarjetas.creaTarjetaCoordenadas(new File("tarjetas.txt"), 4, 3);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
