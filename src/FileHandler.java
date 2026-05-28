import java.io.*;
import java.util.ArrayList;

public class FileHandler {

    public ArrayList<Hero> loadHeroes(String fileName) {
        ArrayList<Hero> list = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                int id = Integer.parseInt(data[0]);
                String name = data[1];
                int level = Integer.parseInt(data[2]);
                String status = data[3];
                String type = data[4];

                if (type.equals("Warrior")) {
                    list.add(new Warrior(id, name, level, status));
                } else {
                    list.add(new Mage(id, name, level, status));
                }
            }

        } catch (Exception e) {
            System.out.println("File error");
        }

        return list;
    }

    public void saveHeroes(String fileName, ArrayList<Hero> heroes) {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {

            for (Hero h : heroes) {

                String type = (h instanceof Warrior) ? "Warrior" : "Mage";

                bw.write(h.getId() + "," + h.getName() + "," + h.getLevel() + "," + h.getStatus() + "," + type);
                bw.newLine();
            }

        } catch (Exception e) {
            System.out.println("File write error");
        }
    }
}