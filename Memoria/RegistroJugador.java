package Memoria; 

public class RegistroJugador {
    private String nombreJugador;
    private int movimientos;
    private String tiempo;
    private String nivel;
    private String temas;
    private int puntuacion;

    public RegistroJugador(String nombreJugador, int movimientos, String tiempo2, String nivel, String temas, int puntuacion) {
        this.nombreJugador = nombreJugador;
        this.movimientos = movimientos;
        this.tiempo = tiempo2;
        this.nivel = nivel;
        this.temas = temas;
        this.puntuacion = puntuacion;
    }

    public String getNombreJugador() {
        return nombreJugador;
    }

    public int getMovimientos() {
        return movimientos;
    }

    public String getTiempo() {
        return tiempo;
    }

    public String getNivel() {
        return nivel;
    }

    public String getTemas() {
        return temas;
    }

    public int getPuntuacion(){
        return puntuacion;
    }

    @Override
    public String toString() {
        return "Jugador: " + nombreJugador + "Movimientos: " + movimientos + "Tiempo: " + tiempo + "Nivel: " + nivel + "Tema: " + temas + "Puntuación: " + puntuacion;
    }
}


