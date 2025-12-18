package com.cft.skillupdaters;

import com.cft.Fighter;

import java.util.List;
import java.util.Random;

public interface FighterSkillUpdater {
    double getWeight();
    double getSkillIncrease(Fighter fighter, List<Fighter> otherFighters, Random random);
}
