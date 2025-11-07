public class Triunghi extends Figura {
    protected double a, b, c;

    public Triunghi(String nume, String culoare, double a, double b, double c) {
        super(nume, culoare);
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public boolean esteValid() {
        return (a + b > c) && (a + c > b) && (b + c > a);
    }

    @Override
    public double calculeazaPerimetru() {
        return a + b + c;
    }

    @Override
    public double calculeazaArie() {
        double p = calculeazaPerimetru() / 2;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }

    @Override
    public void descriere() {
        System.out.println("Triunghi (" + getNume() + ") cu laturile: a=" + a + ", b=" + b + ", c=" + c);
    }
}