import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        GuildManager gm = new GuildManager();
        FileHandler fh = new FileHandler();

        String file = "heroes.txt";

        gm.setHeroes(fh.loadHeroes(file));

        int choice;

        do {

            System.out.println("\n=== HERO'S GUILD MANAGER ===");
            System.out.println("1. Add Hero");
            System.out.println("2. View Heroes");
            System.out.println("3. Update Hero");
            System.out.println("4. Delete Hero");
            System.out.println("5. Evaluate Hero");
            System.out.println("6. Save & Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Level: ");
                    int level = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Status: ");
                    String status = sc.nextLine();

                    System.out.print("Type (Warrior/Mage): ");
                    String type = sc.nextLine();

                    if (type.equals("Warrior")) {
                        gm.addHero(new Warrior(id, name, level, status));
                    } else {
                        gm.addHero(new Mage(id, name, level, status));
                    }
                    break;

                case 2:
                    gm.viewHeroes();
                    break;

                case 3:
                    System.out.print("ID: ");
                    int uid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Name: ");
                    String n = sc.nextLine();

                    System.out.print("Level: ");
                    int l = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Status: ");
                    String s = sc.nextLine();

                    gm.updateHero(uid, n, l, s);
                    break;

                case 4:
                    System.out.print("ID: ");
                    gm.deleteHero(sc.nextInt());
                    break;

                case 5:
                    System.out.print("ID: ");
                    gm.evaluateHero(sc.nextInt());
                    break;

                case 6:
                    fh.saveHeroes(file, gm.getHeroes());
                    System.out.println("Saved & Exit");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}