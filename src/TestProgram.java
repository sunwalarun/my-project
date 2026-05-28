public class TestProgram {

    public static void main(String[] args) {

        GuildManager gm = new GuildManager();

        // Test Add Hero
        Warrior w = new Warrior(1, "Arun", 5, "Active");
        gm.addHero(w);

        if (gm.getHeroes().size() == 1) {
            System.out.println("Add Hero Test Passed");
        } else {
            System.out.println("Add Hero Test Failed");
        }

        // Test Find Hero
        Hero h = gm.findHero(1);

        if (h != null) {
            System.out.println("Find Hero Test Passed");
        } else {
            System.out.println("Find Hero Test Failed");
        }

        // Test Delete Hero
        gm.deleteHero(1);

        if (gm.getHeroes().size() == 0) {
            System.out.println("Delete Hero Test Passed");
        } else {
            System.out.println("Delete Hero Test Failed");
        }
    }
}