public class Mage extends Hero {

    public Mage(int id, String name, int level, String status) {
        super(id, name, level, status);
    }

    @Override
    public void evaluate() {
        level += 3;
        System.out.println("✔ Mage evaluated! Level: " + level);
    }
}