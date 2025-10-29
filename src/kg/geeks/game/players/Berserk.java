package kg.geeks.game.players;

import kg.geeks.game.logic.RPG_Game;

public class Berserk extends Hero {
    public Berserk(String name, int health, int damage) {
        super(name, health, damage, SuperAbility.BLOCK_REVERT);
    }

    @Override
    public void applySuperPower(Boss boss, Hero[] heroes) {
        int blocked = RPG_Game.random.nextInt(5, 16);
        boss.setHealth(boss.getHealth() - blocked);
        System.out.println(getName() + " blocked " + blocked + " and hit back!");
    }
}
