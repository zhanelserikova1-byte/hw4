package com.narxoz;

import com.narxoz.composite.*;
import com.narxoz.engine.RaidEngine;

public class Main {

    public static void main(String[] args) {

        HeroUnit hero1 = new HeroUnit("Knight",100,20);
        HeroUnit hero2 = new HeroUnit("Mage",80,25);

        EnemyUnit enemy1 = new EnemyUnit("Orc",90,18);
        EnemyUnit enemy2 = new EnemyUnit("Goblin",60,15);

        PartyComposite heroes = new PartyComposite("Heroes");
        heroes.add(hero1);
        heroes.add(hero2);

        PartyComposite enemies = new PartyComposite("Enemies");
        enemies.add(enemy1);
        enemies.add(enemy2);

        RaidGroup raidA = new RaidGroup("Alliance Raid");
        raidA.add(heroes);

        RaidGroup raidB = new RaidGroup("Monster Raid");
        raidB.add(enemies);

        raidA.printTree("");
        raidB.printTree("");

        RaidEngine engine = new RaidEngine();
        engine.runRaid(raidA,raidB);
    }
}