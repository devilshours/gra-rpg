
public class Warrior extends Character implements Attackable {
    private int strength;

    public Warrior(String name, int level, int health, int strength) {
        super(name, level, health);
        this.strength = strength;
    }

    public int getStrength() {
        return strength;
    }

    public void setStrength(int strength) {
        this.strength = strength;
    }

    @Override
    public int basicAttack() {
        return super.basicAttack() + strength;  // Bazowy + siła
    }

    @Override
    public int specialAttack() {
        return super.specialAttack() + (strength * 2);  // Bazowy + siła * 2
    }

    @Override
    public int attack() {
        return basicAttack();
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Siła: " + strength);
    }
}