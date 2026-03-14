package com.narxoz.bridge;

public class SingleTargetSkill extends Skill {

    public SingleTargetSkill(EffectImplementor effect) {
        super(effect);
    }

    public int useSkill(int baseDamage) {
        return effect.applyEffect(baseDamage);
    }
}
