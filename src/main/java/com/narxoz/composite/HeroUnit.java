package com.narxoz.composite;

public class HeroUnit implements CombatNode {

    private String name;
    private int health;
    private int attack;

    public HeroUnit(String name, int health, int attack) {
        this.name = name;
        this.health = health;
        this.attack = attack;
    }

    @Override
    public int getAttackPower() {
        if (!isAlive()) return 0;
        return attack;
    }

    @Override
    public void takeDamage(int damage) {
        health -= damage;
        if (health < 0) health = 0;
    }

    @Override
    public boolean isAlive() {
        return health > 0;
    }

    @Override
    public void printTree(String indent) {
        System.out.println(indent + "Hero: " + name + " HP:" + health);
    }
}
