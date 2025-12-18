package com.cft.skillupdaters;

import com.cft.Fighter;

import java.util.List;
import java.util.Random;

public class GaussianRandomSkillUpdater implements FighterSkillUpdater {
    private final double weight;
    private final double mean, stdDev;

    public GaussianRandomSkillUpdater(double weight, double mean, double stdDev) {
        this.weight = weight;
        this.mean = mean;
        this.stdDev = stdDev;
    }

    @Override
    public double getWeight() {
        return this.weight;
    }

    @Override
    public double getSkillIncrease(Fighter fighter, List<Fighter> otherFighters, Random random) {
        return random.nextGaussian(this.mean, this.stdDev);
    }
}
