package taller.notas;

/**
 * Representa a un estudiante con sus dos notas parciales (escala de 0 a 10).
 */
public class Estudiante {

    private final String nombre;
    private final double nota1;
    private final double nota2;

    public Estudiante(String nombre, double nota1, double nota2) {
        this.nombre = nombre;
        this.nota1 = nota1;
        this.nota2 = nota2;
    }

    public String getNombre() {
        return nombre;
    }

    public double getNota1() {
        return nota1;
    }

    public double getNota2() {
        return nota2;
    }
}
