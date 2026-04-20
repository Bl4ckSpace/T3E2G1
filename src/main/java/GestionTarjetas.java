import java.io.*;
import java.util.HashMap;

public class GestionTarjetas {

    public HashMap<String, Tarjeta> creaTarjetaCoordenadas(File archivoTarjeta, int numFilas, int numColumnas) throws Exception {
        HashMap<String, Tarjeta> tarjetas = new HashMap<>();
        try (BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(archivoTarjeta))) {
            for (int i = 0; i < numFilas; i++) {

                for (int j = 0; j < numColumnas; j++) {

                }
            }
        } catch (IOException e) {
            System.out.println("Error de escritura.v ");
        }
    }
}
