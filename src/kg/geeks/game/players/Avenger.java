package kg.geeks.game.players;

import kg.geeks.game.logic.RPG_Game;

public class Avenger extends Hero {
    public Avenger(String name, int health, int damage) {
        super(name, health, damage, SuperAbility.TEAM_SHIELD);
    }

    @Override
    public void applySuperPower(Boss boss, Hero[] heroes) {
        int chance = RPG_Game.random.nextInt(1, 6); // 20% шанс
        if (chance == 1) {
            System.out.println("Avenger создал щит! Команда не получает урон в этом раунде!");
            boss.setDamage(0);
        } else {
            boss.setDamage(50);
        }
    }
}
