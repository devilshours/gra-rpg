import java.util.Scanner;
import java.util.Random;


public class GameMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        Warrior warrior = new Warrior("Thor", 5, 100, 20);
        Enemy enemy = new Enemy("Goblin", 3, 50, 10);

        System.out.println("=== Info o postaciach ===");
        warrior.displayInfo();
        System.out.println();
        enemy.displayInfo();
        System.out.println();
        System.out.println("=== Symulacja walki - Ty kontrolujesz wojownika! ===");
        System.out.println("Wpisz 'b' dla basic attack lub 's' dla special attack.");
        System.out.println();

        for (int turn = 1; turn <= 3; turn++) {
            System.out.println("=== Tura " + turn + " ===");

            System.out.print("Twój wybór ataku dla " + warrior.getName() + ": ");
            String choice = scanner.nextLine().toLowerCase();

            int damage = 0;
            if (choice.equals("b")) {
                damage = warrior.basicAttack();  // Wybór: basic attack
                System.out.println(warrior.getName() + " używa basic attack za " + damage + " obrażeń!");
            } else if (choice.equals("s")) {
                damage = warrior.specialAttack();  // Wybór: special attack
                System.out.println(warrior.getName() + " używa special attack za " + damage + " obrażeń!");
            } else {
                System.out.println("Nieprawidłowy wybór! Użyto domyślnego basic attack.");
                damage = warrior.basicAttack();  // Domyślnie basic attack
            }

            enemy.takeDamage(damage);


            if (enemy.getHealth() <= 0) {
                System.out.println(enemy.getName() + " został pokonany!");
                break;
            }
            boolean enemyChoosesBasic = random.nextBoolean();
            if (enemyChoosesBasic) {
                damage = enemy.basicAttack();
                System.out.println(enemy.getName() + " używa basic attack za " + damage + " obrażeń!");
            } else {
                damage = enemy.specialAttack();
                System.out.println(enemy.getName() + " używa special attack za " + damage + " obrażeń!");
            }

            warrior.takeDamage(damage);

            if (warrior.getHealth() <= 0) {
                System.out.println(warrior.getName() + " został pokonany!");
                break;
            }

            System.out.println("Zdrowie po turze: " + warrior.getName() + " - " + warrior.getHealth() + ", " + enemy.getName() + " - " + enemy.getHealth());
            System.out.println();
        }

        System.out.println("\n=== Końcowe wyniki ===");
        warrior.displayInfo();
        System.out.println();
        enemy.displayInfo();
        scanner.close();
    }
}