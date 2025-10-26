
public class Archer extends Character implements Attackable {

    private int agility;

    public Archer(String name, int level, int health, int agility) {
        super(name, level, health);
        this.agility = agility;
    }

    public int getAgility() {
        return agility;
    }

    public void setAgility(int agility) {
        this.agility = agility;
    }

    @Override
    public int basicAttack() {
        return super.basicAttack() + agility;
    }

    @Override
    public int specialAttack() {
        return super.specialAttack() + (agility * 3);
    }

    @Override
    public int attack() {
        return basicAttack();
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Zręczność: " + agility);
    }
}