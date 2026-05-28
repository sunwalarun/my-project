import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class HeroGUI implements ActionListener {

    private JFrame frame;

    private JTextField idField;
    private JTextField nameField;
    private JTextField levelField;
    private JTextField statusField;
    private JTextField typeField;

    private JTable table;
    private DefaultTableModel model;

    private JButton addButton;
    private JButton viewButton;
    private JButton searchButton;
    private JButton sortButton;
    private JButton deleteButton;
    private JButton evaluateButton;

    private GuildManager gm = new GuildManager();
    private FileHandler fh = new FileHandler();

    String file = "heroes.txt";

    public HeroGUI() {

        gm.setHeroes(fh.loadHeroes(file));

        frame = new JFrame("Hero Guild Manager GUI");
        frame.setSize(750, 550);
        frame.setLayout(new FlowLayout());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.add(new JLabel("ID"));
        idField = new JTextField(10);
        frame.add(idField);

        frame.add(new JLabel("Name"));
        nameField = new JTextField(10);
        frame.add(nameField);

        frame.add(new JLabel("Level"));
        levelField = new JTextField(10);
        
        frame.add(levelField);

        frame.add(new JLabel("Status"));
        statusField = new JTextField(10);
        frame.add(statusField);

        frame.add(new JLabel("Type"));
        typeField = new JTextField(10);
        frame.add(typeField);

        addButton = new JButton("Add Hero");
        viewButton = new JButton("View Heroes");
        searchButton = new JButton("Search Hero");
        sortButton = new JButton("Sort Heroes");
        deleteButton = new JButton("Delete Hero");
        evaluateButton = new JButton("Evaluate Hero");

        frame.add(addButton);
        frame.add(viewButton);
        frame.add(searchButton);
        frame.add(sortButton);
        frame.add(deleteButton);
        frame.add(evaluateButton);

        addButton.addActionListener(this);
        viewButton.addActionListener(this);
        searchButton.addActionListener(this);
        sortButton.addActionListener(this);
        deleteButton.addActionListener(this);
        evaluateButton.addActionListener(this);

        String[] columns = {"ID", "Name", "Level", "Status", "Type"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setPreferredSize(new Dimension(700, 300));
        frame.add(scroll);

        showHeroesInTable();

        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == addButton) {

            int id = Integer.parseInt(idField.getText());
            String name = nameField.getText();
            int level = Integer.parseInt(levelField.getText());
            String status = statusField.getText();
            String type = typeField.getText();

            if (type.equalsIgnoreCase("Warrior")) {
                gm.addHero(new Warrior(id, name, level, status));
            } else {
                gm.addHero(new Mage(id, name, level, status));
            }

            showHeroesInTable();
            JOptionPane.showMessageDialog(frame, "Hero added successfully!");
        }

        if (e.getSource() == viewButton) {
            showHeroesInTable();
        }

        if (e.getSource() == searchButton) {

            int id = Integer.parseInt(idField.getText());

            Hero h = gm.findHero(id);

            model.setRowCount(0);

            if (h != null) {
                String type = (h instanceof Warrior) ? "Warrior" : "Mage";

                model.addRow(new Object[] {
                        h.getId(),
                        h.getName(),
                        h.getLevel(),
                        h.getStatus(),
                        type
                });

                JOptionPane.showMessageDialog(frame, "Hero found!");
            } else {
                JOptionPane.showMessageDialog(frame, "Hero not found!");
            }
        }

        if (e.getSource() == sortButton) {

            gm.sortHeroesByLevel();
            showHeroesInTable();

            JOptionPane.showMessageDialog(frame, "Heroes sorted by level!");
        }

        if (e.getSource() == deleteButton) {

            int id = Integer.parseInt(idField.getText());

            gm.deleteHero(id);
            showHeroesInTable();

            JOptionPane.showMessageDialog(frame, "Hero deleted!");
        }

        if (e.getSource() == evaluateButton) {

            int id = Integer.parseInt(idField.getText());

            gm.evaluateHero(id);
            showHeroesInTable();

            JOptionPane.showMessageDialog(frame, "Hero evaluated!");
        }

        fh.saveHeroes(file, gm.getHeroes());
    }

    public void showHeroesInTable() {

        model.setRowCount(0);

        for (Hero h : gm.getHeroes()) {

            String type = (h instanceof Warrior) ? "Warrior" : "Mage";

            model.addRow(new Object[] {
                    h.getId(),
                    h.getName(),
                    h.getLevel(),
                    h.getStatus(),
                    type
            });
        }
    }

    public static void main(String[] args) {

        new HeroGUI();
    }
}