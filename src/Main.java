public class Main {
    public static void main(String[] args) {

        Programmer programmer = new Programmer("Айжигит", "Programmer", "Google");

        Dancer dancer = new Dancer("Нуржан", "Dancer", "KG Dance");

        Singer singer = new Singer("Азамат", "Singer", "Mirbek Band");

        System.out.println(programmer);
        programmer.coding();

        System.out.println(dancer);
        dancer.dancing();

        System.out.println(singer);
        singer.singing();
        singer.playGuitar();
    }
}
