public class Character {

    private String name;
    private int level;
    private int health;

    public Character(String name, int level, int health) {
        this.name = name;
        this.level = level;
        this.health = health;
    }

    public String getName() {
        return name;
    }

    public int getLevel() {
        return level;
    }

    public int getHealth() {
        return health;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public int basicAttack() {
        return level * 5;
    }

    public int specialAttack() {
        return level * 10;
    }

    public void takeDamage(int damage) {
        this.health -= damage;
        if (this.health < 0) {
            this.health = 0;
        }
    }

    public void displayInfo() {
        System.out.println("Imię: " + name + ", Poziom: " + level + ", Zdrowie: " + health);
    }
}