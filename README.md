# Proyect Academy - Sistema de Estudiantes

Proyecto de consola en Java que gestiona estudiantes con `HashMap` y persistencia en JSON usando Gson.

## Estructura

- `src/main/java/com/proyectacademy/SistemaEstudiantes.java`: programa principal.
- `data/estudiantes.json`: archivo de persistencia (se crea/actualiza automaticamente).
- `lib/`: carpeta para bibliotecas locales opcionales.
- `pom.xml`: dependencias y configuracion Maven.

## Ejecutar con Maven

1. Compilar:
   `mvn compile`
2. Ejecutar:
   `mvn exec:java`

## Nota sobre bibliotecas

La biblioteca Gson se gestiona con Maven desde `pom.xml`. Si prefieres manejo manual, puedes colocar el JAR en `lib/` y compilar con `-cp`.
