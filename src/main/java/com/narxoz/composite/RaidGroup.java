package com.narxoz.composite;

import java.util.ArrayList;
import java.util.List;

public class RaidGroup implements CombatNode {

    private String name;
    private List<CombatNode> groups = new ArrayList<>();

    public RaidGroup(String name) {
        this.name = name;
    }

    public void add(CombatNode node) {
        groups.add(node);
    }

    @Override
    public int getAttackPower() {

        int sum = 0;

        for (CombatNode node : groups) {
            if (node.isAlive())
                sum += node.getAttackPower();
        }

        return sum;
    }

    @Override
    public void takeDamage(int damage) {

        for (CombatNode node : groups) {
            if (node.isAlive())
                node.takeDamage(damage);
        }
    }

    @Override
    public boolean isAlive() {

        for (CombatNode node : groups) {
            if (node.isAlive())
                return true;
        }

        return false;
    }

    @Override
    public void printTree(String indent) {

        System.out.println(indent + "RaidGroup: " + name);

        for (CombatNode node : groups) {
            node.printTree(indent + "  ");
        }
    }
}