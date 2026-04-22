import java.io.*;

import java.util.HashSet;

public class GestionTarjetas {

    private static final String LETRAS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";

    public void creaTarjetaCoordenadas(File archivoTarjeta, int numFilas, int numColumnas) throws Exception {
        StringBuilder numerosEncabezado = new StringBuilder("     ");
        StringBuilder celdas;
        HashSet<String> caracteresUsados = new HashSet<>();

        try (PrintWriter pw = new PrintWriter(new FileWriter(archivoTarjeta))) {
            for (int j = 1; j <= numColumnas; j++) {
                numerosEncabezado.append(j);
                if (j < numColumnas) numerosEncabezado.append("     ");
            }
            pw.println(numerosEncabezado);

            for (int i = 1; i <= numFilas; i++) {
                celdas = new StringBuilder();
                celdas.append(LETRAS.charAt(i - 1)).append("    ");
                for (int j = 1; j <= numColumnas; j++) {
                    celdas.append(generarCeldaSinRepetir(caracteresUsados));
                    if (j < numColumnas) celdas.append("    ");
                }
                pw.println(celdas);
            }

        } catch (IOException e) {
            throw new Exception("Error de escritura.");
        }
    }

    private String generarCeldaSinRepetir(HashSet<String> caracteresUsados) {
        String celda;
        do {
            celda = "" + LETRAS.charAt((int) (Math.random() * LETRAS.length()))
                       + LETRAS.charAt((int) (Math.random() * LETRAS.length()));
        } while (caracteresUsados.contains(celda));
        caracteresUsados.add(celda);
        return celda;
    }
}
