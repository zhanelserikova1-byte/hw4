package com.narxoz.composite;

public interface CombatNode {

    int getAttackPower();

    void takeDamage(int damage);

    boolean isAlive();

    void printTree(String indent);
}
