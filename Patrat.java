public class Patrat extends Dreptunghi {
    public Patrat(String culoare, double latura) {
        super(culoare, latura, latura);
        setNume("Patrat");
    }

    @Override
    public void descriere() {
        System.out.println("Patrat de culoare " + culoare + " cu latura=" + lungime);
    }
}