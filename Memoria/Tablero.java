package Memoria;

import java.util.*;

public class Tablero {
    private List<Carta> cartas; 

    public Tablero(List<String> emojis) { 
        cartas = new ArrayList<>(); 
        for (String emoji : emojis) {
            cartas.add(new Carta(emoji)); 
            cartas.add(new Carta(emoji)); 
        }
        Collections.shuffle(cartas); 
    }


    public List<Carta> getCartas() { 
        return cartas; 
    }

    public Carta getCarta(int index) { 
        if (index >= 0 && index < cartas.size()) { 
            return cartas.get(index); 
        }
        return null;
    }

    public boolean todasDescubiertas() {
        for (Carta carta : cartas) { 
            if (!carta.estaDescubierta()) { 
                return false;
            }
        }
        return true;
    }
    public void reiniciar() {
        for (Carta carta : cartas) {
            carta.setDescubierta(false);
        }
        Collections.shuffle(cartas);
    }
}



