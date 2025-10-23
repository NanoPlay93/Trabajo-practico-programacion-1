package juego;


import java.awt.Color;
import java.awt.Font;
import entorno.Entorno;
import entorno.InterfaceJuego;

public class Juego extends InterfaceJuego
{
	// El objeto Entorno que controla el tiempo y otros
	private Entorno entorno;
    // Tamaño y configuración del tablero
    private int filas = 5;
    private int columnas = 9;
    private int tamañoCelda = 100;
    private int offsetX = 300; // margen izquierdo para cartas
    private int offsetY = 100; // margen superior para el tablero

	// Variables y métodos propios de cada grupo
	private Zombis Zombi;

	
	Juego()
	{
		// Inicializa el objeto entorno
		this.entorno = new Entorno(this, "Proyecto para TP", 1200, 800);
		
		// Inicializar lo que haga falta para el juego
		// ...
		
		// Inicia el juego!
		this.entorno.iniciar();
		
	}

	/**
	 * Durante el juego, el método tick() será ejecutado en cada instante y 
	 * por lo tanto es el método más importante de esta clase. Aquí se debe 
	 * actualizar el estado interno del juego para simular el paso del tiempo 
	 * (ver el enunciado del TP para mayor detalle).
	 */
	public void tick(){
        // Fondo general
        entorno.dibujarRectangulo(600, 400, 1200, 800, 0, new Color(60, 120, 60));

        // Dibujar tablero con colores alternados
        dibujarTablero();

        // Dibujar panel lateral y superior
        dibujarPaneles();

        // Texto de ejemplo
        entorno.cambiarFont("Arial", 24, Color.WHITE);
        entorno.escribirTexto("Eliminados: 9", 900, 50);
        entorno.escribirTexto("Restantes: 38", 1050, 50);
        entorno.escribirTexto("Tiempo: 120", 900, 80);
    }


	private void dibujarTablero() {
	    for (int fila = 0; fila < filas; fila++) {
	        for (int col = 0; col < columnas; col++) {
	            // Centrar cada celda
	            int x = offsetX + col * tamañoCelda + tamañoCelda / 2;
	            int y = offsetY + fila * tamañoCelda + tamañoCelda / 2;

	            // Alternar colores
	            if ((fila + col) % 2 == 0)
	                entorno.dibujarRectangulo(x, y, tamañoCelda, tamañoCelda, 0, new Color(120, 200, 120));
	            else
	                entorno.dibujarRectangulo(x, y, tamañoCelda, tamañoCelda, 0, new Color(100, 180, 100));
	        }
	    }
	}
    
    private void dibujarPaneles() {
        // Panel lateral izquierdo (cartas de plantas)
        entorno.dibujarRectangulo(100, 400, 180, 800, 0, new Color(80, 80, 80));

        // Encabezado superior
        entorno.dibujarRectangulo(600, 50, 1200, 100, 0, new Color(50, 50, 50));
    }

	@SuppressWarnings("unused")
	public static void main(String[] args)
	{
		Juego juego = new Juego();
	}
}
