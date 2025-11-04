package org.example;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {

    // ============== CASO 4: EMPLEADOS ==============
    public static void caso4Empleados() {
        System.out.println("============== EJERCICIO 4: EMPLEADOS ==============\n");

        List<Empleado> empleados = Arrays.asList(
                new Empleado("Carlos Sanchez", "Ventas", 3500.00, 38),
                new Empleado("Ana Gomez", "Recursos Humanos", 2800.00, 29),
                new Empleado("Luis Rodriguez", "Ventas", 4800.00, 41),
                new Empleado("Laura Fernandez", "Marketing", 2900.00, 33),
                new Empleado("Pedro Martinez", "Ventas", 4200.00, 28),
                new Empleado("Sofia Perez", "Recursos Humanos", 3300.00, 39),
                new Empleado("Javier Torres", "Marketing", 2500.00, 25),
                new Empleado("Maria Diaz", "Marketing", 3000.00, 31)
        );

        // 1. Empleados con salario > 3000, ordenados por salario descendente
        System.out.println("1. Empleados con sueldo superior a $3000 (ordenados de mayor a menor):");
        empleados.stream()
                .filter(e -> e.getSalario() > 3000)
                .sorted(Comparator.comparingDouble(Empleado::getSalario).reversed())
                .forEach(System.out::println);

        // 2. Salario promedio general
        System.out.println("\n2. Sueldo promedio de todos los empleados:");
        double salarioPromedio = empleados.stream()
                .mapToDouble(Empleado::getSalario)
                .average()
                .orElse(0.0);
        System.out.printf("  $%.2f\n", salarioPromedio);

        // 3. Agrupar por departamento y sumar salarios
        System.out.println("\n3. Total de sueldos por seccion:");
        Map<String, Double> salariosPorDepartamento = empleados.stream()
                .collect(Collectors.groupingBy(
                        Empleado::getDepartamento,
                        Collectors.summingDouble(Empleado::getSalario)
                ));
        salariosPorDepartamento.forEach((dept, total) ->
                System.out.printf("  %s: $%.2f\n", dept, total));

        // 4. Los 2 empleados más jóvenes
        System.out.println("\n4. Los 2 empleados de menor edad:");
        empleados.stream()
                .sorted(Comparator.comparingInt(Empleado::getEdad))
                .limit(2)
                .map(Empleado::getNombre)
                .forEach(nombre -> System.out.println("  - " + nombre));
    }

    // ============== CASO 3: LIBROS ==============
    public static void caso3Libros() {
        System.out.println("============== EJERCICIO 3: LIBROS ==============\n");

        List<Libro> libros = Arrays.asList(
                new Libro("El Alquimista", "Paulo Coelho", 192, 15.50),
                new Libro("El Hobbit", "J.R.R. Tolkien", 320, 22.00),
                new Libro("1984", "George Orwell", 328, 12.99),
                new Libro("Don Quijote de la Mancha", "Miguel de Cervantes", 863, 28.50),
                new Libro("La Odisea", "Homero", 448, 18.99),
                new Libro("La Divina Comedia", "Dante Alighieri", 798, 25.95),
                new Libro("Guerra y Paz", "León Tolstói", 1225, 35.99),
                new Libro("Hamlet", "William Shakespeare", 342, 14.00)
        );

        // 1. Títulos de libros con más de 300 páginas, ordenados alfabéticamente
        System.out.println("1. Libros que tienen mas de 300 paginas (ordenados por titulo):");
        libros.stream()
                .filter(l -> l.getPaginas() > 300)
                .map(Libro::getTitulo)
                .sorted()
                .forEach(titulo -> System.out.println("  - " + titulo));

        // 2. Promedio de páginas
        System.out.println("\n2. Cantidad de paginas promedio:");
        double promedioPaginas = libros.stream()
                .mapToInt(Libro::getPaginas)
                .average()
                .orElse(0.0);
        System.out.printf("  %.2f páginas\n", promedioPaginas);

        // 3. Agrupar por autor y contar libros
        System.out.println("\n3. Numero de libros por escritor:");
        Map<String, Long> librosPorAutor = libros.stream()
                .collect(Collectors.groupingBy(
                        Libro::getAutor,
                        Collectors.counting()
                ));
        librosPorAutor.forEach((autor, cantidad) ->
                System.out.printf("  %s: %d libro(s)\n", autor, cantidad));

        // 4. Libro más caro
        System.out.println("\n4. El libro de mayor precio:");
        libros.stream()
                .max(Comparator.comparingDouble(Libro::getPrecio))
                .ifPresent(libro -> System.out.println("  " + libro));
    }

    // ============== CASO 2: PRODUCTOS ==============
    public static void caso2Productos() {
        System.out.println("============== EJERCICIO 2: PRODUCTOS ==============\n");

        List<Producto> productos = Arrays.asList(
                new Producto("Teclado Mecanico", "Perifericos", 120.00, 35),
                new Producto("Monitor 27 pulgadas", "Monitores", 250.50, 50),
                new Producto("Mouse Gamer", "Perifericos", 70.00, 80),
                new Producto("Silla Ergonomica", "Muebles", 350.00, 15),
                new Producto("Laptop 15 pulgadas", "Computadoras", 1100.00, 10),
                new Producto("Proyector 4K", "Proyectores", 450.00, 12),
                new Producto("Modem 5G", "Redes", 90.00, 40),
                new Producto("Hub USB-C", "Accesorios", 25.00, 60)
        );

        // 1. Productos con precio > 100, ordenados por precio descendente
        System.out.println("1. Productos con valor mayor a $100 (ordenados por valor):");
        productos.stream()
                .filter(p -> p.getPrecio() > 100)
                .sorted(Comparator.comparingDouble(Producto::getPrecio).reversed())
                .forEach(System.out::println);

        // 2. Agrupar por categoría y calcular stock total
        System.out.println("\n2. Cantidad de items por clase:");
        Map<String, Integer> stockPorCategoria = productos.stream()
                .collect(Collectors.groupingBy(
                        Producto::getCategoria,
                        Collectors.summingInt(Producto::getStock)
                ));
        stockPorCategoria.forEach((cat, stock) ->
                System.out.printf("  %s: %d unidades\n", cat, stock));

        // 3. String con nombre;precio separados por ";"
        System.out.println("\n3. Productos en formato 'nombre;precio':");
        String productosConcatenados = productos.stream()
                .map(p -> p.getNombre() + ";" + p.getPrecio())
                .collect(Collectors.joining(";"));
        System.out.println(productosConcatenados);

        // 4. Precio promedio general y por categoría
        System.out.println("\n4. Valor promedio:");
        double precioPromedioGeneral = productos.stream()
                .mapToDouble(Producto::getPrecio)
                .average()
                .orElse(0.0);
        System.out.printf("  General: $%.2f\n", precioPromedioGeneral);

        System.out.println("  Por clase:");
        Map<String, Double> promedioPorCategoria = productos.stream()
                .collect(Collectors.groupingBy(
                        Producto::getCategoria,
                        Collectors.averagingDouble(Producto::getPrecio)
                ));
        promedioPorCategoria.forEach((cat, promedio) ->
                System.out.printf("    %s: $%.2f\n", cat, promedio));
    }

    // ============== CASO 1: ALUMNOS ==============
    public static void caso1Alumnos() {
        System.out.println("============== EJERCICIO 1: ALUMNOS ==============\n");

        List<Alumno> alumnos = Arrays.asList(
                new Alumno("Laura Garcia", 8.2, "6C"),
                new Alumno("Juan Martinez", 6.5, "6D"),
                new Alumno("Ana Lopez", 9.5, "6C"),
                new Alumno("Carlos Perez", 7.9, "6D"),
                new Alumno("Maria Rodriguez", 6.8, "6C"),
                new Alumno("David Sanchez", 8.9, "6D"),
                new Alumno("Elena Gomez", 9.9, "6C"),
                new Alumno("Miguel Fernandez", 7.2, "6D")
        );

        // 1. Nombres de aprobados (≥7) en mayúsculas y ordenados
        System.out.println("1. Estudiantes que aprobaron (calificacion ≥ 7) en mayusculas:");
        List<String> aprobados = alumnos.stream()
                .filter(a -> a.getNota() >= 7)
                .map(a -> a.getNombre().toUpperCase())
                .sorted()
                .collect(Collectors.toList());
        aprobados.forEach(System.out::println);

        // 2. Promedio general de notas
        System.out.println("\n2. Calificacion promedio de todos los estudiantes:");
        double promedioGeneral = alumnos.stream()
                .mapToDouble(Alumno::getNota)
                .average()
                .orElse(0.0);
        System.out.printf("Promedio: %.2f\n", promedioGeneral);

        // 3. Agrupar alumnos por curso
        System.out.println("\n3. Estudiantes agrupados por division:");
        Map<String, List<Alumno>> alumnosPorCurso = alumnos.stream()
                .collect(Collectors.groupingBy(Alumno::getCurso));
        alumnosPorCurso.forEach((curso, lista) -> {
            System.out.println("Division " + curso + ":");
            lista.forEach(a -> System.out.println("  - " + a.getNombre()));
        });

        // 4. Los 3 mejores promedios
        System.out.println("\n4. Las 3 calificaciones mas altas:");
        alumnos.stream()
                .sorted(Comparator.comparingDouble(Alumno::getNota).reversed())
                .limit(3)
                .forEach(a -> System.out.printf("  %s - Calificacion: %.2f\n", a.getNombre(), a.getNota()));
    }

    public static void main(String[] args) {
        caso4Empleados();
        System.out.println("\n" + "-".repeat(80) + "\n");
        caso3Libros();
        System.out.println("\n" + "-".repeat(80) + "\n");
        caso2Productos();
        System.out.println("\n" + "-".repeat(80) + "\n");
        caso1Alumnos();
    }
}
