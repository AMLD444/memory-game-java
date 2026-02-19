package Memoria;

public class Carta {
    private boolean descubierta; 
    private String emoji; 

    public Carta (String emoji){ 
        this.descubierta = false; 
        this.emoji = emoji; 
    }

    public boolean estaDescubierta(){ 
        return descubierta; // devuleve si la carta fue descubierta o no 
    }

    public void setDescubierta(boolean descubierta){ 
        this.descubierta = descubierta; 
    }

    public String getEmoji() { 
        return emoji; // Devuelve el emoji asociado con la carta
    }
    
    @Override
    public String toString() {
        if (descubierta){
        // si la carta fue descubierta, muestra el par de cartas 
            return emoji; 
        } else{
        // si no fue descubierta, vuelvo a mostrar el valor ¿?
            return ""; 
        }
    }
}



