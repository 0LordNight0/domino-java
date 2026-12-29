
import java.util.ArrayList;

/**
 *
 * 
 */
public class Baraja {

    private ArrayList<Ficha> caja;

    public Baraja() {
        caja = new ArrayList<Ficha>();
    }

    public ArrayList<Ficha> getCaja() {
        return caja;
    }

    public void setCaja(ArrayList<Ficha> caja) {
        this.caja = caja;
    }

    public void generar() {
        //sumarle solo un lado primero limite 6
        for (int i = 0; i <= 6; i++) {
            for (int j = i; j <= 6; j++) {
                caja.add(new Ficha(i, j));
            }
        }
    }

    public void barajar(int intensidad) {

        for (int i = 0; i < intensidad; i++) {

            for (int j = 0; j < caja.size(); j++) {

                int random = (int) (Math.random() * caja.size());

                Ficha temp = caja.get(j);
                caja.set(j, caja.get(random));
                caja.set(random, temp);

            }
        }

    }

    public static void main(String[] args) {
        Baraja baraja = new Baraja();
        baraja.generar();
        baraja.barajar(2);
        System.out.println(baraja.getCaja().toString());
//        System.out.println(baraja.getCaja().size());

    }

}
