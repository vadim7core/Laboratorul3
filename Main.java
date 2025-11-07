public class Main {
    public static void main(String[] args) {
        Figura[] figuri = {
                new Patrat("roșu", 4),
                new Dreptunghi("albastru", 3, 5),
                new TriunghiOarecare("verde", 3, 4, 5),
                new TriunghiDreptunghic("galben", 3, 4, 5),
                new TriunghiEchilateral("mov", 6)
        };

        for (Figura f : figuri) {
            f.descriere();
            System.out.println("Arie: " + f.calculeazaArie());
            System.out.println("Perimetru: " + f.calculeazaPerimetru());
            System.out.println("-----------------------------------------------------------------------");
        }
    }
}
