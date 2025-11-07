public class Dreptunghi extends Patrulater {
    protected double lungime;
    protected double latime;

    public Dreptunghi(String culoare, double lungime, double latime) {
        super("Dreptunghi", culoare);
        this.lungime = lungime;
        this.latime = latime;
    }

    @Override
    public double calculeazaArie() {
        return lungime * latime;
    }

    @Override
    public double calculeazaPerimetru() {
        return 2 * (lungime + latime);
    }

    @Override
    public void descriere() {
        System.out.println("Dreptunghi de culoare " + culoare +
                " cu lungime=" + lungime + ", latime=" + latime);
    }
}