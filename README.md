# Menú de retos en Java

Programa de consola en Java con un menú interactivo que reúne cinco pequeños retos. Lo hice en el módulo de **Programación** del CFGS de Desarrollo de Aplicaciones Multiplataforma (DAM) en Linkia FP, a partir de una plantilla de proyecto proporcionada en clase.

## Qué hace

Al ejecutarlo aparece un menú que se repite hasta que el usuario elige **0**:

| Opción | Reto | Qué practica |
|---|---|---|
| 1 | Ficha de usuario: pide un nombre y lo muestra en mayúsculas con su número de letras | `Scanner`, `String` (`toUpperCase`, `trim`, `length`) |
| 2 | Sorteo de taquilla: asigna un número aleatorio del 1 al 30 | `Random` |
| 3 | Fecha de cita: muestra año, mes y día de una fecha | `LocalDate` |
| 4 | Cartel de aviso: construye un texto de varias líneas | `StringBuilder` |
| 5 | Presupuesto breve: suma importes y redondea a 2 decimales | `double`, `Math.round` |
| 0 | Salir | |

Si el usuario escribe algo que no es un número, el programa muestra "Opcion no valida" y vuelve al menú en lugar de cerrarse con un error (`try/catch` con `NumberFormatException`).

## Conceptos de Java que usa

- Bucle `while` y menú con `switch`
- Métodos estáticos (un método por reto)
- Control de errores con `try/catch`
- Clases de la API estándar: `Scanner`, `Random`, `LocalDate`, `StringBuilder`, `Math`

## Cómo ejecutarlo

Es un proyecto Maven creado con NetBeans.

- **En NetBeans:** abre el proyecto y pulsa *Run*.
- **Desde la terminal:**

```bash
javac -d out src/main/java/com/mycompany/global/Global.java
java -cp out com.mycompany.global.Global
```

## Autor

Juan David Caicedo Moreno · Estudiante de DAM en Linkia FP (Barcelona)
