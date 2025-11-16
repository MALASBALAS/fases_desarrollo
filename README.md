# Programa de gestión de proyecto — tareas en hilos

## Descripción

Programa que simula la ejecución de las fases de un proyecto en hilos para demostrar dependencias entre tareas y sincronización mediante espera (join).

## Funcionamiento

4 tareas ejecutadas cada una en su propio hilo. Las dependencias son:

- La construcción (Codificación) no comienza hasta que finalicen Análisis y Diseño.
- Las Pruebas no comienzan hasta que finalice Diseño.

Las duraciones son fijas (simuladas con sleep).

## Tiempos de cada apartado

- Análisis: 3 segundos
- Diseño: 2 segundos
- Codificación: 1 segundo
- Pruebas: 2 segundos

## Cómo compilar y ejecutar

1. Compilar:

```bash
mvn package
```

2. Ejecutar:

```bash
java -cp target/classes es.tiernoparla.alvaro.Main
```
