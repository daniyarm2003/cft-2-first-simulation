package com.cft.skillstates;

import com.cft.Fighter;

import java.util.List;

public class FighterNeutralSkillState implements FighterSkillState {
    private final double weight;

    public FighterNeutralSkillState(double weight) {
        this.weight = weight;
    }

    @Override
    public double getWeight(Fighter fighter, List<Fighter> otherFighters) {
        return this.weight;
    }

    @Override
    public double getModifiedSkillIncrease(Fighter fighter, double baseIncrease) {
        return baseIncrease;
    }
}
