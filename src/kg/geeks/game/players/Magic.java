package kg.geeks.game.players;

public class Magic extends Hero {
    public Magic(String name, int health, int damage) {
        super(name, health, damage, SuperAbility.BOOST);
    }

    @Override
    public void applySuperPower(Boss boss, Hero[] heroes) {
        for (Hero hero : heroes) {
            if (hero != this && hero.getHealth() > 0) {
                hero.setDamage(hero.getDamage() + 5);
            }
        }
        System.out.println("Magic boosted team’s damage by +5");
    }
}
