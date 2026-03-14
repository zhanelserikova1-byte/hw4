package com.narxoz.composite;

import java.util.ArrayList;
import java.util.List;

public class PartyComposite implements CombatNode {

    private String name;
    private List<CombatNode> members = new ArrayList<>();

    public PartyComposite(String name) {
        this.name = name;
    }

    public void add(CombatNode node) {
        members.add(node);
    }

    @Override
    public int getAttackPower() {

        int sum = 0;

        for (CombatNode node : members) {
            if (node.isAlive())
                sum += node.getAttackPower();
        }

        return sum;
    }

    @Override
    public void takeDamage(int damage) {

        for (CombatNode node : members) {
            if (node.isAlive()) {
                node.takeDamage(damage);
            }
        }
    }

    @Override
    public boolean isAlive() {

        for (CombatNode node : members) {
            if (node.isAlive())
                return true;
        }

        return false;
    }

    @Override
    public void printTree(String indent) {

        System.out.println(indent + "Party: " + name);

        for (CombatNode node : members) {
            node.printTree(indent + "  ");
        }
    }
}
