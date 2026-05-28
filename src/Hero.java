public abstract class Hero {

    protected int id;
    protected String name;
    protected int level;
    protected String status;

    public Hero(int id, String name, int level, String status) {
        this.id = id;
        this.name = name;
        this.level = level;
        this.status = status;
    }

    public abstract void evaluate();

    public int getId() { return id; }
    public String getName() { return name; }
    public int getLevel() { return level; }
    public String getStatus() { return status; }

    public void setName(String name) { this.name = name; }
    public void setLevel(int level) { this.level = level; }
    public void setStatus(String status) { this.status = status; }

    public void display() {
        System.out.println(id + "," + name + "," + level + "," + status);
    }
}