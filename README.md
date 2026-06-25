# Juego de Memoria de Cartas

Este proyecto es una práctica de Android en la que se desarrolla un juego de memoria de cartas con dos pantallas principales: una pantalla de inicio y un tablero de juego .

## Descripción

La aplicación permite al usuario comenzar una partida desde la pantalla inicial y acceder a un tablero donde debe encontrar parejas de cartas.  
Durante la partida se controlan los intentos, los aciertos y el récord del jugador, mostrando el resultado al finalizar el juego .

## Objetivo del proyecto

El objetivo de esta práctica es desarrollar una aplicación Android interactiva que permita poner en práctica el uso de actividades, layouts, lógica de juego, recursos multimedia y gestión del estado de la partida .

## Funcionalidades

- Pantalla de inicio para comenzar la partida .
- Tablero de juego con cartas ocultas y emparejamiento .
- Control de intentos, aciertos y récord .
- Mezcla aleatoria del tablero en cada partida .
- Inclusión de imágenes para las cartas.
- Inclusión de sonidos asociados a los animales .
- Pantalla final con el récord conseguido .

## Tecnologías utilizadas

- Android Studio [file:2].
- Kotlin o Java para la lógica de la aplicación [file:2].
- XML para los layouts [file:2].
- Recursos multimedia: imágenes y sonidos [file:2].

## Estructura del proyecto

```bash
app/
├── src/
│   └── main/
│       ├── java/
│       │   └── MainActivity
│       │   └── GameActivity
│       ├── res/
│       │   ├── layout/
│       │   ├── drawable-v24/
│       │   └── raw/
│       └── AndroidManifest.xml
```

## Pantallas principales

### Pantalla de inicio
La primera pantalla muestra el acceso al juego y permite iniciar la partida mediante un botón .

### Pantalla del tablero
La segunda pantalla contiene el tablero con las cartas. Allí el jugador debe descubrir parejas hasta completar el juego.

## Funcionamiento

1. El usuario abre la aplicación y ve la pantalla inicial .
2. Pulsa el botón de jugar para iniciar la partida .
3. Se abre la pantalla del tablero con las cartas mezcladas .
4. El jugador selecciona cartas para encontrar parejas.
5. El sistema comprueba si las cartas coinciden y actualiza los contadores .
6. Cuando se completa el tablero, se muestra el récord final .

## Lógica del juego

La clase `MainActivity` se encarga de lanzar el juego y enlazar las pantallas, heredando de `AppCompatActivity` .  
La clase `GameActivity` gestiona toda la lógica de la partida: carga del tablero, selección de cartas, control de intentos, aciertos, sonidos e imágenes .  
Además, el método de barajado permite que cada partida tenga una disposición diferente de cartas .

## Recursos del proyecto

- `drawable-v24/`: imágenes de los animales usados en el juego .
- `raw/`: sonidos de los animales .
- `AndroidManifest.xml`: configuración general de la aplicación y actividades .

## Resultado final

El juego funciona correctamente en un dispositivo físico o emulador, mostrando primero la pantalla de inicio, después el tablero y finalmente la pantalla con el récord conseguido al terminar la partida .
