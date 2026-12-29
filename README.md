# Dominó en Java

Base de un juego de dominó para consola. Genera las 28 fichas, las baraja y las reparte entre los jugadores (4 jugadores con 7 fichas cada uno).

## Estructura

- `Ficha`: una ficha con sus dos lados
- `Baraja`: genera y baraja las fichas
- `Jugador`: guarda la mano de cada jugador
- `Domino`: reparte e imprime las manos

## Cómo ejecutarlo

Abrí la carpeta como proyecto en NetBeans, o desde la terminal:

```bash
javac -d build src/*.java
java -cp build Domino
```

## Pendiente

- Turnos y reglas de la partida.
