public class Programmer extends Person {
    private String companyName;

    public Programmer(String name, String designation, String companyName) {
        super(name, designation);
        this.companyName = companyName;
    }

    public void coding() {
        System.out.println("Код жазып жатат");
    }

    @Override
    public String toString() {
        return super.toString() + ", Компаниясы: " + companyName;
    }
}
