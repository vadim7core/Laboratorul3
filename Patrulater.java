public class Patrulater extends Figura {
    protected int numarLaturi = 4;

    public Patrulater(String nume, String culoare) {
        super(nume, culoare);
    }

    @Override
    public void descriere() {
        System.out.println("Patrulater (" + getNume() + ") cu 4 laturi, culoare: " + culoare);
    }
}