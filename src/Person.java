public class Person {
    protected String name;
    protected String designation;

    public Person(String name, String designation) {
        this.name = name;
        this.designation = designation;
    }

    public void learn() {
        System.out.println("Үйрөнүп жатат");
    }

    public void walk() {
        System.out.println("Жүрүп жатат");
    }

    public void eat() {
        System.out.println("Тамак жеп жатат");
    }

    @Override
    public String toString() {
        return "Аты: " + name + ", Кызматы: " + designation;
    }
}
