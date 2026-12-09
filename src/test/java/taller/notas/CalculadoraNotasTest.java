package taller.notas;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import org.junit.Test;

/**
 * Pruebas automáticas de las reglas de negocio.
 * Si alguien cambia una regla por error, una de estas pruebas falla
 * y el pipeline NO despliega a producción.
 */
public class CalculadoraNotasTest {

    private final CalculadoraNotas calculadora = new CalculadoraNotas();

    @Test
    public void elPromedioEsLaMediaDeLasDosNotas() {
        Estudiante e = new Estudiante("Prueba", 8.0, 6.0);
        assertEquals("El promedio de 8.0 y 6.0 debe ser 7.0", 7.0, calculadora.calcularPromedio(e), 0.001);
    }

    @Test
    public void conPromedioSieteApruebaJusto() {
        Estudiante e = new Estudiante("Prueba", 7.0, 7.0);
        assertEquals("Con promedio 7.0 el estudiante debe APROBAR", "APROBADO", calculadora.determinarEstado(e));
    }

    @Test
    public void conPromedioSeisVaASupletorio() {
        Estudiante e = new Estudiante("Prueba", 6.0, 6.0);
        assertEquals("Con promedio 6.0 el estudiante debe ir a SUPLETORIO", "SUPLETORIO", calculadora.determinarEstado(e));
    }

    @Test
    public void conPromedioCincoVaASupletorioJusto() {
        Estudiante e = new Estudiante("Prueba", 5.0, 5.0);
        assertEquals("Con promedio 5.0 el estudiante debe ir a SUPLETORIO", "SUPLETORIO", calculadora.determinarEstado(e));
    }

    @Test
    public void conPromedioMenorACincoReprueba() {
        Estudiante e = new Estudiante("Prueba", 4.0, 5.0);
        assertEquals("Con promedio 4.5 el estudiante debe REPROBAR", "REPROBADO", calculadora.determinarEstado(e));
    }

    @Test
    public void unaNotaMayorADiezNoSeAcepta() {
        Estudiante e = new Estudiante("Prueba", 11.0, 8.0);
        assertThrows("Una nota de 11 debe rechazarse", IllegalArgumentException.class,
                () -> calculadora.calcularPromedio(e));
    }

    @Test
    public void unaNotaNegativaNoSeAcepta() {
        Estudiante e = new Estudiante("Prueba", -1.0, 8.0);
        assertThrows("Una nota negativa debe rechazarse", IllegalArgumentException.class,
                () -> calculadora.calcularPromedio(e));
    }

    @Test
    public void conPromedioNueveOmasEsExcelente() {
        Estudiante e = new Estudiante("Prueba", 9.0, 9.0);
        assertEquals("Con promedio 9.0 el estudiante debe tener estado EXCELENTE", "EXCELENTE", calculadora.determinarEstado(e));
    }
}
