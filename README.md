# Buscaminas (Java Swing)

Juego Buscaminas con niveles (Fácil/Intermedio/Difícil), banderas, y ranking persistente.

## Requisitos

- Java (JDK) 8+ (recomendado 17)
- (Opcional) VS Code

## Estructuras de datos usadas

- Matriz 2D (boolean[][]) para minas y JButton[][] para el tablero
- ArrayList para almacenar el ranking
- Pila (Stack) propia con lista enlazada para expansión de celdas vacías

## Algoritmos

- Ordenamiento: MergeSort (recursivo) para ordenar el ranking por puntaje descendente
- Recursividad: MergeSort (caso base: tamaño <= 1)

## Compilar y ejecutar

### Windows (CMD)

mkdir out
dir /s /b src\*.java > sources.txt
javac -d out @sources.txt
java -cp out buscaminas.ui.BuscaminasGUI

### Linux/Mac

mkdir -p out
find src -name "\*.java" > sources.txt
javac -d out @sources.txt
java -cp out buscaminas.ui.BuscaminasGUI

## Uso

- Click izquierdo: abrir celda
- Click derecho: poner/quitar bandera
- Botón Reiniciar: nuevo tablero
- El ranking se guarda en `ranking.csv`

## Arquitectura (simple)

BuscaminasGUI (UI)
├─ Tablero: JButton[][] botones
├─ Minas: boolean[][] minas
├─ Expansión vacíos: Pila<Cell>
└─ Ranking: Ranking ── guarda/lee ──> ranking.csv
