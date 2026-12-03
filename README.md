# U4-ejercicio1
# Sistema de Reproducción Multimedia Universal

## Objetivo principal del ejercicio

Desarrollar un sistema de reproducción multimedia en Java aplicando los conceptos de herencia, abstracción y polimorfismo.

## Descripción

El sistema permite reproducir diferentes tipos de contenidos multimedia mediante una estructura común llamada `Reproducible`.

Se implementaron tres clases concretas:

- **Cancion:** reproduce canciones mostrando su título y artista.
- **Video:** reproduce videos mostrando su título y calidad.
- **Podcast:** reproduce episodios mostrando el programa y el nombre del episodio.

La clase `Reproductor` recibe cualquier objeto de tipo `Reproducible` y ejecuta su método `reproducir()`.

## Conceptos aplicados

- Clases abstractas.
- Herencia.
- Sobrescritura de métodos (`@Override`).
- Polimorfismo.
- Colecciones mediante `ArrayList`.

## Resultado

El programa permite recorrer una lista de contenidos multimedia heterogéneos y reproducir cada uno mediante una operación común, demostrando el funcionamiento del polimorfismo en Java.


![U4 ejercicio1](U4%20ejercicio1.png)
