
import java.util.ArrayList;

/**
 *
 * 
 */
public class Domino {

    private Baraja baraja;
    private ArrayList<Jugador> jugadores;
    private int turno;
    private int cantidadJugadores;
    private int cantidadFichas;

    public Domino(int cantidadJugadores, int cantidadFichas) {
        this.baraja = new Baraja();
        this.jugadores = new ArrayList<>();
        this.turno = 0;
        this.cantidadJugadores = cantidadJugadores;
        this.cantidadFichas = cantidadFichas;
        this.baraja.generar();
        this.baraja.barajar(2);
    }

    public Baraja getBaraja() {
        return baraja;
    }

    public void setBaraja(Baraja baraja) {
        this.baraja = baraja;
    }

    public ArrayList<Jugador> getJugadores() {
        return jugadores;
    }

    public void setJugadores(ArrayList<Jugador> jugadores) {
        this.jugadores = jugadores;
    }

    public int getTurno() {
        return turno;
    }

    public void setTurno(int turno) {
        this.turno = turno;
    }

    public int getCantidadJugadores() {
        return cantidadJugadores;
    }

    public void setCantidadJugadores(int cantidadJugadores) {
        this.cantidadJugadores = cantidadJugadores;
    }

    public int getCantidadFichas() {
        return cantidadFichas;
    }

    public void setCantidadFichas(int cantidadFichas) {
        this.cantidadFichas = cantidadFichas;
    }

    public void repartir() {
        for (int i = 0; i < cantidadJugadores; i++) {
            jugadores.add(new Jugador(i));
            for (int j = 0; j < cantidadFichas; j++) {
                Ficha ficha = baraja.getCaja().remove(0);
                jugadores.get(i).getMano().add(ficha);
            }
        }
    }
    
    public void imprimir(){
        for (int i = 0; i < cantidadJugadores; i++) {
            getJugadores().get(i).imprimir();
        }
    }
    
    public static void main(String[] args) {
        Domino domino = new Domino(4, 7);
        domino.repartir();
        domino.imprimir();
    }

}
