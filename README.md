# Trabajo Práctico de Programación Funcional en Java

## Descripción

Este proyecto es un trabajo práctico de la materia de Desarrollo de Software, que demuestra el uso de la programación funcional en Java a través de la API de Streams. El programa presenta cuatro casos de estudio diferentes, cada uno con su propio conjunto de datos y operaciones de procesamiento.

## Casos de Estudio

El programa está dividido en cuatro casos, cada uno enfocado en un dominio diferente:

### 1. Gestión de Alumnos

Se procesa una colección de `Alumno` para realizar las siguientes operaciones:
-   Filtrar y mostrar los nombres de los alumnos aprobados (nota >= 7).
-   Calcular la nota promedio de todos los alumnos.
-   Agrupar a los alumnos por curso.
-   Identificar y mostrar a los tres alumnos con las notas más altas.

### 2. Catálogo de Productos

Se manipula una lista de `Producto` para:
-   Encontrar y ordenar productos con un precio superior a $100.
-   Calcular el stock total de productos por categoría.
-   Generar una cadena de texto con los nombres y precios de los productos.
-   Calcular el precio promedio, tanto general como por categoría de producto.

### 3. Biblioteca de Libros

Se analiza una colección de `Libro` para:
-   Listar los títulos de los libros con más de 300 páginas.
-   Calcular el promedio de páginas de todos los libros.
-   Contar cuántos libros ha escrito cada autor.
-   Encontrar el libro con el precio más elevado.

### 4. Administración de Empleados

Se trabaja con una lista de `Empleado` para:
-   Filtrar y ordenar los empleados con un salario superior a $2000.
-   Calcular el salario promedio de toda la plantilla.
-   Calcular la suma total de salarios por departamento.
-   Identificar a los dos empleados más jóvenes de la empresa.

## Tecnologías Utilizadas

-   Java
-   API de Streams de Java 8
-   Gradle