public class Singer extends Person {
    private String bandName;

    public Singer(String name, String designation, String bandName) {
        super(name, designation);
        this.bandName = bandName;
    }

    public void singing() {
        System.out.println("Ырдап жатат");
    }

    public void playGuitar() {
        System.out.println("Гитара ойноп жатат");
    }

    @Override
    public String toString() {
        return super.toString() + ", Группасы: " + bandName;
    }
}
