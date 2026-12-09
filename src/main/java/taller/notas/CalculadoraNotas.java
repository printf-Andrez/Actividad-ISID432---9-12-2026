package taller.notas;

/**
 * Reglas de negocio del sistema de notas.
 *
 * Promedio >= 9.0            -> EXCELENTE
 * Promedio >= 7.0            -> APROBADO
 * Promedio >= 5.0 y < 7.0    -> SUPLETORIO
 * Promedio < 5.0             -> REPROBADO
 */
public class CalculadoraNotas {

    public static final double NOTA_MINIMA = 0.0;
    public static final double NOTA_MAXIMA = 10.0;
    public static final double NOTA_APROBACION = 7.0;
    public static final double NOTA_SUPLETORIO = 5.0;
    public static final double NOTA_EXCELENCIA = 9.0;

    /** Calcula el promedio simple de las dos notas, redondeado a 2 decimales. */
    public double calcularPromedio(Estudiante e) {
        validarNota(e.getNota1());
        validarNota(e.getNota2());
        double promedio = (e.getNota1() + e.getNota2()) / 2;
        return Math.round(promedio * 100.0) / 100.0;
    }

    /** Devuelve EXCELENTE, APROBADO, SUPLETORIO o REPROBADO según el promedio. */
    public String determinarEstado(Estudiante e) {
        double promedio = calcularPromedio(e);
        if (promedio >= NOTA_EXCELENCIA){
            return "EXCELENTE";
        } else if (promedio >= NOTA_APROBACION) {
            return "APROBADO";
        } else if (promedio >= NOTA_SUPLETORIO) {
            return "SUPLETORIO";
        } else {
            return "REPROBADO";
        }
    }

    private void validarNota(double nota) {
        if (nota < NOTA_MINIMA || nota > NOTA_MAXIMA) {
            throw new IllegalArgumentException(
                    "Nota fuera de rango (" + nota + "). Debe estar entre 0 y 10.");
        }
    }
}
