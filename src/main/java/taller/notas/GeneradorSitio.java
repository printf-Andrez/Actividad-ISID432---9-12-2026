package taller.notas;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

/**
 * Genera la página web de "producción": lee la configuración y los estudiantes,
 * aplica las reglas de CalculadoraNotas y escribe target/site/index.html.
 *
 * No necesitas modificar esta clase en el taller.
 */
public class GeneradorSitio {

    public static void main(String[] args) throws IOException {
        Properties config = new Properties();
        try (InputStream in = GeneradorSitio.class.getResourceAsStream("/app.properties")) {
            config.load(new java.io.InputStreamReader(in, StandardCharsets.UTF_8));
        }
        List<Estudiante> estudiantes = leerEstudiantes();
        CalculadoraNotas calculadora = new CalculadoraNotas();

        String sistema = config.getProperty("sistema.nombre", "Sistema de notas");
        String version = config.getProperty("sistema.version", "1.0");
        String equipo = config.getProperty("equipo.nombre", "Equipo");
        String commit = System.getenv().getOrDefault("GITHUB_SHA", "local");
        String commitCorto = commit.length() > 7 ? commit.substring(0, 7) : commit;
        String fecha = ZonedDateTime.now(ZoneId.of("America/Guayaquil"))
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        StringBuilder filas = new StringBuilder();
        for (Estudiante e : estudiantes) {
            String estado = calculadora.determinarEstado(e);
            filas.append("<tr><td>").append(html(e.getNombre())).append("</td><td>")
                 .append(e.getNota1()).append("</td><td>").append(e.getNota2()).append("</td><td>")
                 .append(calculadora.calcularPromedio(e)).append("</td><td class='")
                 .append(estado.toLowerCase()).append("'>").append(estado).append("</td></tr>\n");
        }

        String pagina = """
                <!DOCTYPE html>
                <html lang="es"><head><meta charset="utf-8">
                <meta name="viewport" content="width=device-width, initial-scale=1">
                <title>%s</title>
                <style>
                 body{font-family:Calibri,Arial,sans-serif;max-width:820px;margin:40px auto;padding:0 16px;color:#111}
                 h1{margin-bottom:4px} .meta{color:#444;margin-top:0}
                 .version{display:inline-block;background:#2683C6;color:#fff;padding:4px 12px;border-radius:12px;font-weight:bold}
                 table{border-collapse:collapse;width:100%%;margin-top:24px;font-size:18px}
                 th,td{border:1px solid #ccc;padding:8px;text-align:left} th{background:#DEEBF7}
                 .aprobado{color:#1b7a3a;font-weight:bold} .supletorio{color:#a86400;font-weight:bold}
                 .reprobado{color:#b00020;font-weight:bold} .excelente{color:#2683C6;font-weight:bold}
                 footer{margin-top:32px;color:#555;font-size:14px}
                </style></head><body>
                <h1>%s</h1>
                <p class="meta">Equipo: %s</p>
                <span class="version">Versión %s</span>
                <table><tr><th>Estudiante</th><th>Nota 1</th><th>Nota 2</th><th>Promedio</th><th>Estado</th></tr>
                %s</table>
                <footer>Desplegado automáticamente el %s (hora de Ecuador) · commit %s</footer>
                </body></html>
                """.formatted(html(sistema), html(sistema), html(equipo), html(version),
                filas, fecha, commitCorto);

        Path salida = Path.of("target", "site", "index.html");
        Files.createDirectories(salida.getParent());
        Files.writeString(salida, pagina, StandardCharsets.UTF_8);
        System.out.println("Sitio generado: " + salida + " (versión " + version + ", "
                + estudiantes.size() + " estudiantes)");
    }

    private static List<Estudiante> leerEstudiantes() throws IOException {
        List<Estudiante> lista = new ArrayList<>();
        try (InputStream in = GeneradorSitio.class.getResourceAsStream("/estudiantes.csv")) {
            String contenido = new String(in.readAllBytes(), StandardCharsets.UTF_8);
            String[] lineas = contenido.split("\\R");
            for (int i = 1; i < lineas.length; i++) {          // la línea 0 es el encabezado
                String linea = lineas[i].trim();
                if (linea.isEmpty()) {
                    continue;
                }
                String[] p = linea.split(",");
                lista.add(new Estudiante(p[0].trim(),
                        Double.parseDouble(p[1].trim()), Double.parseDouble(p[2].trim())));
            }
        }
        return lista;
    }

    private static String html(String s) {
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }
}
