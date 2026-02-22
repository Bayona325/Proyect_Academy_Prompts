package com.proyectacademy;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class SistemaEstudiantes {

    private static final String ARCHIVO_JSON = "data/estudiantes.json";

    private HashMap<String, Estudiante> estudiantes;
    private Scanner scanner;
    private Gson gson;

    public SistemaEstudiantes() {
        estudiantes = new HashMap<>();
        scanner = new Scanner(System.in);
        gson = new GsonBuilder().setPrettyPrinting().create();
    }

    public static void main(String[] args) {
        SistemaEstudiantes sistema = new SistemaEstudiantes();
        sistema.cargarDatos();
        sistema.ejecutarMenu();
    }

    private void ejecutarMenu() {
        int opcion;
        do {
            System.out.println("\n===== SISTEMA DE GESTION DE ESTUDIANTES =====");
            System.out.println("1. Agregar estudiante");
            System.out.println("2. Consultar estudiante por ID");
            System.out.println("3. Mostrar todos los estudiantes");
            System.out.println("4. Actualizar estudiante");
            System.out.println("5. Eliminar estudiante");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opcion: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Entrada invalida. Debe ingresar un numero.");
                opcion = 0;
            }

            switch (opcion) {
                case 1:
                    agregarEstudiante();
                    break;
                case 2:
                    consultarPorId();
                    break;
                case 3:
                    mostrarTodos();
                    break;
                case 4:
                    actualizarEstudiante();
                    break;
                case 5:
                    eliminarEstudiante();
                    break;
                case 6:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 6);

        scanner.close();
    }

    private void agregarEstudiante() {
        System.out.print("Ingrese ID: ");
        String id = scanner.nextLine().trim();

        if (estudiantes.containsKey(id)) {
            System.out.println("Ya existe un estudiante con ese ID.");
            return;
        }

        System.out.print("Ingrese nombre: ");
        String nombre = scanner.nextLine().trim();

        int edad;
        try {
            System.out.print("Ingrese edad: ");
            edad = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Edad invalida.");
            return;
        }

        System.out.print("Ingrese carrera: ");
        String carrera = scanner.nextLine().trim();

        Estudiante estudiante = new Estudiante(id, nombre, edad, carrera);
        estudiantes.put(id, estudiante);
        guardarDatos();
        System.out.println("Estudiante agregado correctamente.");
    }

    private void consultarPorId() {
        System.out.print("Ingrese ID a consultar: ");
        String id = scanner.nextLine().trim();

        Estudiante estudiante = estudiantes.get(id);
        if (estudiante == null) {
            System.out.println("No se encontro estudiante con ID: " + id);
        } else {
            System.out.println("Estudiante encontrado:");
            System.out.println(estudiante);
        }
    }

    private void mostrarTodos() {
        if (estudiantes.isEmpty()) {
            System.out.println("No hay estudiantes registrados.");
            return;
        }

        System.out.println("\n--- LISTA DE ESTUDIANTES ---");
        for (Map.Entry<String, Estudiante> entry : estudiantes.entrySet()) {
            System.out.println(entry.getValue());
        }
    }

    private void actualizarEstudiante() {
        System.out.print("Ingrese ID del estudiante a actualizar: ");
        String id = scanner.nextLine().trim();

        Estudiante estudiante = estudiantes.get(id);
        if (estudiante == null) {
            System.out.println("No existe estudiante con ese ID.");
            return;
        }

        System.out.print("Nuevo nombre (" + estudiante.getNombre() + "): ");
        String nombre = scanner.nextLine().trim();
        if (!nombre.isEmpty()) {
            estudiante.setNombre(nombre);
        }

        System.out.print("Nueva edad (" + estudiante.getEdad() + "): ");
        String edadTexto = scanner.nextLine().trim();
        if (!edadTexto.isEmpty()) {
            try {
                estudiante.setEdad(Integer.parseInt(edadTexto));
            } catch (NumberFormatException e) {
                System.out.println("Edad invalida. No se actualizo la edad.");
            }
        }

        System.out.print("Nueva carrera (" + estudiante.getCarrera() + "): ");
        String carrera = scanner.nextLine().trim();
        if (!carrera.isEmpty()) {
            estudiante.setCarrera(carrera);
        }

        guardarDatos();
        System.out.println("Estudiante actualizado correctamente.");
    }

    private void eliminarEstudiante() {
        System.out.print("Ingrese ID del estudiante a eliminar: ");
        String id = scanner.nextLine().trim();

        Estudiante eliminado = estudiantes.remove(id);
        if (eliminado == null) {
            System.out.println("No existe estudiante con ese ID.");
        } else {
            guardarDatos();
            System.out.println("Estudiante eliminado correctamente.");
        }
    }

    private void cargarDatos() {
        File archivo = new File(ARCHIVO_JSON);

        if (!archivo.exists()) {
            System.out.println("Archivo JSON no encontrado. Se iniciara con datos vacios.");
            return;
        }

        try (FileReader reader = new FileReader(archivo)) {
            Type tipo = new TypeToken<HashMap<String, Estudiante>>() {}.getType();
            HashMap<String, Estudiante> datos = gson.fromJson(reader, tipo);

            if (datos != null) {
                estudiantes = datos;
            }

            System.out.println("Datos cargados correctamente desde JSON.");
        } catch (Exception e) {
            System.out.println("Error al cargar datos: " + e.getMessage());
        }
    }

    private void guardarDatos() {
        try (FileWriter writer = new FileWriter(ARCHIVO_JSON)) {
            gson.toJson(estudiantes, writer);
        } catch (Exception e) {
            System.out.println("Error al guardar datos: " + e.getMessage());
        }
    }

    static class Estudiante {
        private String id;
        private String nombre;
        private int edad;
        private String carrera;

        public Estudiante(String id, String nombre, int edad, String carrera) {
            this.id = id;
            this.nombre = nombre;
            this.edad = edad;
            this.carrera = carrera;
        }

        public String getId() { return id; }
        public String getNombre() { return nombre; }
        public int getEdad() { return edad; }
        public String getCarrera() { return carrera; }

        public void setNombre(String nombre) { this.nombre = nombre; }
        public void setEdad(int edad) { this.edad = edad; }
        public void setCarrera(String carrera) { this.carrera = carrera; }

        @Override
        public String toString() {
            return "ID: " + id + ", Nombre: " + nombre + ", Edad: " + edad + ", Carrera: " + carrera;
        }
    }
}
