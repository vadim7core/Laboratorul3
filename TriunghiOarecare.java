public class TriunghiOarecare extends Triunghi {
    public TriunghiOarecare(String culoare, double a, double b, double c) {
        super("Triunghi Oarecare", culoare, a, b, c);
    }

    @Override
    public void descriere() {
        System.out.println("Triunghi oarecare cu laturile: " + a + ", " + b + ", " + c +
                ", culoare: " + culoare);
    }
}