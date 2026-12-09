package taller.notas;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import org.junit.Test;

/**
 * Prueba de DATOS: revisa el archivo estudiantes.csv antes de desplegar.
 * Así un dato mal escrito no llega a producción.
 */
public class DatosEstudiantesTest {

    @Test
    public void cadaFilaTieneNombreYDosNotasValidas() throws Exception {
        String contenido;
        try (InputStream in = getClass().getResourceAsStream("/estudiantes.csv")) {
            contenido = new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
        String[] lineas = contenido.split("\\R");
        for (int i = 1; i < lineas.length; i++) {
            String linea = lineas[i].trim();
            if (linea.isEmpty()) {
                continue;
            }
            int numero = i + 1;
            String[] p = linea.split(",");
            assertEquals("Fila " + numero + " de estudiantes.csv debe tener 3 columnas: nombre,nota1,nota2",
                    3, p.length);
            assertTrue("Fila " + numero + ": el nombre no puede estar vacío", !p[0].trim().isEmpty());
            for (int j = 1; j <= 2; j++) {
                double nota;
                try {
                    nota = Double.parseDouble(p[j].trim());
                } catch (NumberFormatException ex) {
                    throw new AssertionError("Fila " + numero + ": '" + p[j].trim()
                            + "' no es un número. Usa punto decimal, por ejemplo 7.5");
                }
                assertTrue("Fila " + numero + ": la nota " + nota + " está fuera del rango 0 a 10",
                        nota >= 0 && nota <= 10);
            }
        }
    }
}
