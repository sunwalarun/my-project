import java.util.ArrayList;

public class GuildManager {

    private ArrayList<Hero> heroes = new ArrayList<>();

    public void addHero(Hero hero) {
        heroes.add(hero);
        System.out.println("✔ Hero added successfully!");
    }

    public void viewHeroes() {
        for (Hero h : heroes) {
            h.display();
        }
    }

    public Hero findHero(int id) {
        for (Hero h : heroes) {
            if (h.getId() == id) {
                return h;
            }
        }
        return null;
    }

    public void updateHero(int id, String name, int level, String status) {
        Hero h = findHero(id);

        if (h != null) {
            h.setName(name);
            h.setLevel(level);
            h.setStatus(status);
            System.out.println("✔ Hero updated successfully!");
        } else {
            System.out.println("✖ Hero not found!");
        }
    }

    public void deleteHero(int id) {
        Hero h = findHero(id);

        if (h != null) {
            heroes.remove(h);
            System.out.println("✔ Hero deleted successfully!");
        } else {
            System.out.println("✖ Hero not found!");
        }
    }

    public void evaluateHero(int id) {
        Hero h = findHero(id);

        if (h != null) {
            h.evaluate();
        } else {
            System.out.println("✖ Hero not found!");
        }
    }

    public ArrayList<Hero> getHeroes() {
        return heroes;
    }

    public void setHeroes(ArrayList<Hero> heroes) {
        this.heroes = heroes;
    }
    public void sortHeroesByLevel() {
        for (int i = 0; i < heroes.size() - 1; i++) {
            for (int j = 0; j < heroes.size() - i - 1; j++) {

                if (heroes.get(j).getLevel() > heroes.get(j + 1).getLevel()) {

                    Hero temp = heroes.get(j);
                    heroes.set(j, heroes.get(j + 1));
                    heroes.set(j + 1, temp);
                }
            }
        }

        System.out.println("✔ Heroes sorted by level!");
    }
}