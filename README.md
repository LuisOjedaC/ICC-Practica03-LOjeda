# ICC-Practica03-LOjeda
# Práctica 3: Contestadora Telefónica

* **Materia:** Introducción a Ciencias de la Computación
* **Alumno:** Luis Angel Ojeda Cruz
* **Repositorio:** `ICC-Practica03-LOjeda`

## Objetivo

Ejercitar el diseño de clases, la encapsulación, la interacción entre objetos y el manejo de **arreglos de objetos** (`Mensaje[]`) en Java mediante la simulación de una contestadora telefónica sencilla.

## Estructura del proyecto

```text
ICC-Practica03-LOjeda/
├── README.md
└── LOjeda/
    └── practica03/
        └── src/
            └── icc/
                ├── Mensaje.java
                └── Contestadora.java
```

## Clases implementadas

### `Mensaje` (`icc.Mensaje`)
Modela un mensaje telefónico individual con su texto y estado de lectura:
* **Atributos:** `contenido` (`String`) y `escuchado` (`boolean`).
* **Constructores:** por omisión (`Mensaje()`), con contenido inicial (`Mensaje(String)`) y de copia (`Mensaje(Mensaje)`).
* **Métodos:** inspectores (`obtenerContenido`, `obtenerEscuchado`), modificadores (`asignarContenido`, `asignarEscuchado`), `escuchar()` (devuelve el texto y marca el mensaje como leído) y `fueEscuchado()`.

### `Contestadora` (`icc.Contestadora`)
Administra un arreglo de objetos `Mensaje` y proporciona la interfaz de consola:
* **Constructores:** por omisión con capacidad para 10 mensajes (`Contestadora()`) y con capacidad personalizada (`Contestadora(int)`).
* **Métodos:**
  * `agregarMensaje(Mensaje)`: guarda un mensaje en la primera casilla disponible (`null` o ya escuchada) o indica si la contestadora está llena.
  * `escucharMensaje()`: muestra y marca como leído el mensaje no escuchado más reciente.
  * `escucharMensajes()`: muestra y marca como leídos todos los mensajes pendientes en orden, indicando el total escuchado.
  * `main(String[])`: despliega el menú interactivo en consola.

## Compilación y ejecución

Ubícate dentro del directorio `LOjeda/practica03/src` en la terminal y ejecuta:

1. **Compilar las clases:**
   ```bash
   javac icc/Mensaje.java icc/Contestadora.java
   ```

2. **Ejecutar el programa:**
   ```bash
   java icc.Contestadora
   ```

3. **Generar documentación Javadoc (opcional):**
   ```bash
   javadoc -d ../doc icc/Mensaje.java icc/Contestadora.java
   ```

## Ejemplo de uso

```text
Contestadora
1. Agregar mensaje
2. Revisar mensaje reciente
3. Revisar mensajes
4. Salir
Seleccione la opcion --> 1
Introduce Mensaje --> Hola, muy Buenas Tardes.
Contestadora
1. Agregar mensaje
2. Revisar mensaje reciente
3. Revisar mensajes
4. Salir
Seleccione la opcion --> 3
Mensaje 1: Hola, muy Buenas Tardes.
1 mensaje(s) escuchados
```
