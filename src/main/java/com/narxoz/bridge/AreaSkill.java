package com.narxoz.bridge;

public class AreaSkill extends Skill {

    public AreaSkill(EffectImplementor effect) {
        super(effect);
    }

    public int useSkill(int baseDamage) {
        return effect.applyEffect(baseDamage);
    }
}
