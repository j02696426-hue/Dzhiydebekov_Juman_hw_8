package kg.geeks.game.players;

import kg.geeks.game.logic.RPG_Game;

public class Warrior extends Hero {
    public Warrior(String name, int health, int damage) {
        super(name, health, damage, SuperAbility.CRITICAL_DAMAGE);
    }

    @Override
    public void applySuperPower(Boss boss, Hero[] heroes) {
        int coef = RPG_Game.random.nextInt(2, 5);
        int extra = this.getDamage() * coef;
        boss.setHealth(boss.getHealth() - extra);
        System.out.println(getName() + " critically hit for " + extra);
    }
}

