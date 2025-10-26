
public class Enemy extends Character implements Attackable {

    private int evilPower;

    public Enemy(String name, int level, int health, int evilPower) {
        super(name, level, health);
        this.evilPower = evilPower;
    }

    public int getEvilPower() {
        return evilPower;
    }

    public void setEvilPower(int evilPower) {
        this.evilPower = evilPower;
    }

    @Override
    public int basicAttack() {
        return super.basicAttack() + evilPower;
    }

    @Override
    public int specialAttack() {
        return super.specialAttack() + (evilPower * 2);
    }

    @Override
    public int attack() {
        return basicAttack();
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Zła moc: " + evilPower);
    }
}