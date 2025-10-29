package kg.geeks.game.players;

import kg.geeks.game.logic.RPG_Game;

public class Antman extends Hero {
    public Antman(String name, int health, int damage) {
        super(name, health, damage, SuperAbility.SIZE_SHIFT);
    }

    @Override
    public void applySuperPower(Boss boss, Hero[] heroes) {
        boolean increase = RPG_Game.random.nextBoolean();
        if (increase) {
            setHealth(getHealth() + 30);
            setDamage(getDamage() + 5);
            System.out.println("Antman увеличился!");
        } else {
            setHealth(Math.max(0, getHealth() - 20));
            setDamage(Math.max(1, getDamage() - 3));
            System.out.println("Antman уменьшился!");
        }
    }
}
