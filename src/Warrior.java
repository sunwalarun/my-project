public class Warrior extends Hero {

    public Warrior(int id, String name, int level, String status) {
        super(id, name, level, status);
    }

    @Override
    public void evaluate() {
        level += 2;
        System.out.println("✔ Warrior evaluated! Level: " + level);
    }
}