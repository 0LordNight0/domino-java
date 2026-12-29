
import java.util.ArrayList;

/**
 *
 * 
 */
public class Jugador {

    private int id;
    private ArrayList<Ficha> mano;

    public Jugador(int id) {
        this.id = id;
        this.mano = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public ArrayList<Ficha> getMano() {
        return mano;
    }

    public void setMano(ArrayList<Ficha> mano) {
        this.mano = mano;
    }

    public void imprimir() {
        System.out.println("J" + id + mano.toString());
    }

}
