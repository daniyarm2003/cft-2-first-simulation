package com.cft.skillstates;

import com.cft.Fighter;

import java.util.List;

public interface FighterSkillState {
    double getWeight(Fighter fighter, List<Fighter> otherFighters);
    double getModifiedSkillIncrease(Fighter fighter, double baseIncrease);
}
