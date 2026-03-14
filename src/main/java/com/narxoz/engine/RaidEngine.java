package com.narxoz.engine;

import com.narxoz.composite.CombatNode;

public class RaidEngine {

    public void runRaid(CombatNode teamA, CombatNode teamB) {

        int round = 1;

        while (teamA.isAlive() && teamB.isAlive()) {

            System.out.println("Round " + round);

            teamB.takeDamage(teamA.getAttackPower());
            teamA.takeDamage(teamB.getAttackPower());

            round++;
        }

        if (teamA.isAlive())
            System.out.println("Team A wins");
        else
            System.out.println("Team B wins");
    }
}
