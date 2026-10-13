package org.example;

public class Warrior extends Hero {

    private final int armor;

    public Warrior(String name, int maxHealth, int baseAttack, int armor) {
        super(name, maxHealth, baseAttack);
        this.armor = Math.max(armor, MIN_STAT_VALUE);
    }

    public int getArmor() {
        return armor;
    }

    @Override
    public void attack(Hero target) {
        if (target == null) {
            return;
        }
        System.out.println(getName() + " наносит удар мечом по " + target.getName() + "!");
        target.takeDamage(getBaseAttack());
    }

    @Override
    public void takeDamage(int damage) {
        if (damage <= 0) {
            return;
        }
        int finalDamage = damage - armor;
        if (finalDamage < 1) {
            finalDamage = 1;
        }
        System.out.println(getName() + " блокирует " + (damage - finalDamage) + " урона бронёй.");
        super.takeDamage(finalDamage);
    }

    @Override
    public boolean canCast() {
        return getHealth() < getMaxHealth() / 2.0;
    }

    @Override
    public void castSpecialSkill(Hero target) {
        if (target == null || !canCast()) {
            System.out.println("Воин попытался ударить щитом, но потерял равновесие!");
            return;
        }
        int damage = getBaseAttack() + (armor * 2);
        System.out.println(getName() + " использует «Удар щитом» по " + target.getName()
                + " и наносит " + damage + " урона!");
        target.takeDamage(damage);
    }

    @Override
    public boolean needsRest() {
        return getHealth() < getMaxHealth() * 0.15;
    }

    @Override
    public void rest() {
        int healed = armor * 2;
        System.out.println(getName() + " использует «Второе дыхание» и восстанавливает "
                + healed + " HP.");
        heal(healed);
    }

    @Override
    public ActionType makeTurn(Hero target) {
        if (canCast()) {
            castSpecialSkill(target);
            return ActionType.SPECIAL_SKILL;
        }
        if (needsRest()) {
            rest();
            return ActionType.REST;
        }
        attack(target);
        return ActionType.BASE_ATTACK;
    }
}