# Taller DevOps · Sistema de Notas

Repositorio plantilla del taller de DevOps (Desarrollo y Mantenimiento de Software).

Cada commit en `main` activa el pipeline de `.github/workflows/pipeline.yml`:

1. **Compilar**: compila el código Java con Maven.
2. **Pruebas automáticas**: ejecuta las pruebas JUnit (reglas de negocio y datos).
3. **Empaquetar**: construye el JAR y genera la página de producción.
4. **Desplegar a producción**: publica la página en GitHub Pages.

Si una etapa falla, las siguientes no se ejecutan y producción conserva la última versión buena.

## Archivos que editarás en el taller

| Archivo | Para qué |
| --- | --- |
| `src/main/resources/app.properties` | Nombre del sistema, versión y nombres de la pareja |
| `src/main/resources/estudiantes.csv` | Datos que se muestran en producción |
| `src/main/java/taller/notas/CalculadoraNotas.java` | Reglas de negocio |
| `src/test/java/taller/notas/CalculadoraNotasTest.java` | Pruebas de las reglas |

## Primera vez

1. Pulsa **Use this template → Create a new repository** (público).
2. En tu repositorio: **Settings → Pages → Build and deployment → Source: GitHub Actions**.
3. Ve a **Actions → Pipeline DevOps → Run workflow**.
4. Cuando termine, la URL de producción aparece en la etapa **4. Desplegar a producción**.
