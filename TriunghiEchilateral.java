public class TriunghiEchilateral extends Triunghi {
    public TriunghiEchilateral(String culoare, double latura) {
        super("Triunghi Echilateral", culoare, latura, latura, latura);
    }

    @Override
    public double calculeazaArie() {
        return (Math.sqrt(3) / 4) * a * a;
    }

    @Override
    public double calculeazaPerimetru() {
        return 3 * a;
    }

    @Override
    public void descriere() {
        System.out.println("Triunghi echilateral cu latura=" + a + ", culoare: " + culoare);
    }
}