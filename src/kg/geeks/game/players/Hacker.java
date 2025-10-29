package kg.geeks.game.players;

import java.util.Random;

public class Hacker extends Hero {
    private boolean canSteal = true; // способность работает через раунд
    private int stolenAmount; // чтобы знать, сколько он украл
    private Random random = new Random();

    public Hacker(int health, int damage, String name) {
        super("Samurai", health, damage, SuperAbility.DOUBLE_STRIKE);

    }

    @Override
    public void applySuperPower(Boss boss, Hero[] heroes) {
        if (!canSteal) {
            canSteal = true; // Пропускает этот раунд
            return;
        }

        int stealAmount = random.nextInt(30) + 20; // ворует от 20 до 50 HP
        if (boss.getHealth() > stealAmount) {
            boss.setHealth(boss.getHealth() - stealAmount);

            // выбираем случайного героя, кому передаём здоровье
            Hero target;
            do {
                target = heroes[random.nextInt(heroes.length)];
            } while (target.getHealth() <= 0);

            target.setHealth(target.getHealth() + stealAmount);
            this.stolenAmount = stealAmount;

            System.out.println("Hacker украл у босса " + stealAmount +
                    " HP и передал герою " + target.getName());
        }

        canSteal = false; // следующий раунд пропускаем
    }
}
