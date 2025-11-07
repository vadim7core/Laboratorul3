public class TriunghiDreptunghic extends Triunghi {
    public TriunghiDreptunghic(String culoare, double a, double b, double c) {
        super("Triunghi Dreptunghic", culoare, a, b, c);
    }

    public boolean verificaPitagora() {
        double[] l = {a, b, c};
        java.util.Arrays.sort(l);
        return Math.abs(l[0] * l[0] + l[1] * l[1] - l[2] * l[2]) < 0.0001;
    }

    @Override
    public double calculeazaArie() {
        double[] l = {a, b, c};
        java.util.Arrays.sort(l);
        return (l[0] * l[1]) / 2;
    }

    @Override
    public void descriere() {
        System.out.println("Triunghi dreptunghic cu catetele: " + a + ", " + b + ", " + c +
                ", culoare: " + culoare);
    }
}