package com.narxoz.bridge;

public abstract class Skill {

    protected EffectImplementor effect;

    public Skill(EffectImplementor effect) {
        this.effect = effect;
    }

    public abstract int useSkill(int baseDamage);
}