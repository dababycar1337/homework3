package org.example;

public class Mage extends Hero {

    private final int maxMana;
    private int mana;

    public Mage(String name, int maxHealth, int baseAttack, int maxMana) {
        super(name, maxHealth, baseAttack);
        this.maxMana = Math.max(maxMana, MIN_STAT_VALUE);
        this.mana = this.maxMana;
    }

    public int getMaxMana() {
        return maxMana;
    }

    public int getMana() {
        return mana;
    }

    @Override
    public void attack(Hero target) {
        if (target == null) {
            return;
        }
        if (mana >= 10) {
            int damage = getBaseAttack() * 2;
            mana -= 10;
            System.out.println(getName() + " выпускает магический снаряд по " + target.getName()
                    + " и наносит " + damage + " урона! (мана: " + mana + ")");
            target.takeDamage(damage);
        } else {
            int damage = getBaseAttack() / 2;
            mana += 5;
            if (mana > maxMana) {
                mana = maxMana;
            }
            System.out.println(getName() + " бьёт посохом " + target.getName()
                    + " и наносит " + damage + " урона, восстанавливая 5 маны. (мана: " + mana + ")");
            target.takeDamage(damage);
        }
    }

    @Override
    public boolean canCast() {
        return mana >= 25;
    }

    @Override
    public void castSpecialSkill(Hero target) {
        if (target == null || !canCast()) {
            System.out.println("Маг пытается применить «Огненную глыбу», но заклинание срывается!");
            return;
        }
        int damage = getBaseAttack() * 3;
        mana -= 25;
        System.out.println(getName() + " обрушивает «Огненную глыбу» на " + target.getName()
                + " и наносит " + damage + " урона! (мана: " + mana + ")");
        target.takeDamage(damage);
    }

    @Override
    public boolean needsRest() {
        return mana == 0 || getHealth() < getMaxHealth() * 0.3;
    }

    @Override
    public void rest() {
        System.out.println(getName() + " входит в «Исцеляющую медитацию».");
        mana = maxMana;
        heal(getBaseAttack());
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