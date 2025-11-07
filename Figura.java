public class Figura {
    private String nume;
    protected String culoare;

    public Figura(String nume, String culoare) {
        this.nume = nume;
        this.culoare = culoare;
    }

    public String getNume() {
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public double calculeazaArie() {
        return 0;
    }

    public double calculeazaPerimetru() {
        return 0;
    }

    public void descriere() {
        System.out.println("Figura: " + nume + ", culoare: " + culoare);
    }
}