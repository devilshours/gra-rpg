
public class Mage extends Character implements Attackable {
    private int mana;  // Mana maga

    public Mage(String name, int level, int health, int mana) {
        super(name, level, health);
        this.mana = mana;
    }

    public int getMana() {
        return mana;
    }

    public void setMana(int mana) {
        this.mana = mana;
    }

    @Override
    public int basicAttack() {
        return super.basicAttack() + (mana / 2);  // Bazowy + mana / 2
    }

    @Override
    public int specialAttack() {
        return super.specialAttack() + mana;  // Bazowy + cała mana
    }

    @Override
    public int attack() {
        return basicAttack();
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Mana: " + mana);
    }
}