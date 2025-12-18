package com.cft;

public class FighterSkill {
    private final SkillType skillType;
    private double skillLevel;

    public FighterSkill(SkillType skillType, double skillLevel) {
        this.skillType = skillType;
        this.skillLevel = skillLevel;
    }

    public SkillType getSkillType() {
        return this.skillType;
    }

    public String getName() {
        return this.skillType.getName();
    }

    public double getSkillLevel() {
        return this.skillLevel;
    }

    public void setSkillLevel(double skillLevel) {
        this.skillLevel = skillLevel;
    }

    public enum SkillType {
        ATTACK("Attack"), MANA("Mana"), SPEED("Speed"), DEFENSE("Defense");

        private final String name;

        SkillType(String name) {
            this.name = name;
        }

        public String getName() {
            return this.name;
        }
    }
}
