package kg.geeks.game.players;

import kg.geeks.game.logic.RPG_Game;

public class Samurai extends Hero {
    public Samurai(String name, int health, int damage) {
        super(name, health, damage, SuperAbility.DOUBLE_STRIKE);
    }

    @Override
    public void applySuperPower(Boss boss, Hero[] heroes) {
        boolean virus = RPG_Game.random.nextBoolean();
        int amount = RPG_Game.random.nextInt(15, 41);
        if (virus) {
            boss.setHealth(boss.getHealth() - amount);
            System.out.println("Samurai бросил вирус сюрикен! -" + amount);
        } else {
            boss.setHealth(boss.getHealth() + amount);
            System.out.println("Samurai бросил вакцину сюрикен! +" + amount);
        }
    }
}
