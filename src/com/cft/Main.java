package com.cft;

import com.cft.skillstates.FighterNeutralSkillState;
import com.cft.skillstates.FighterSkillStateManager;
import com.cft.skillstates.FighterTrendSkillState;
import com.cft.skillupdaters.DirectCompetitionSkillUpdater;
import com.cft.skillupdaters.GaussianRandomSkillUpdater;
import com.cft.skillupdaters.PositionMaintainSkillUpdater;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.stream.DoubleStream;

public class Main {
    public static void main(String[] args) {
        int initNumFighters = 10;
        int numEvents = 100;

        double initialSkillMean = 25.0;
        double initialSkillStdDev = 10.0;

        Random random = new Random();

        List<Fighter> fighters = new ArrayList<>();

        Map<String, List<Double>> fighterProgCsvData = new HashMap<>();

        for(int i = 0; i < initNumFighters; i++) {
            double initialSkill = random.nextGaussian(initialSkillMean, initialSkillStdDev);
            Fighter fighter = createFighter(i, random, initialSkill);

            fighters.add(fighter);

            String totalKey = getCsvKey(fighter, null);
            fighterProgCsvData.put(totalKey, new ArrayList<>(List.of(fighter.getTotalSkillLevel())));

            for (Iterator<FighterSkill> it = fighter.getSkillData(); it.hasNext(); ) {
                FighterSkill skill = it.next();

                String skillKey = getCsvKey(fighter, skill);
                fighterProgCsvData.put(skillKey, new ArrayList<>(List.of(skill.getSkillLevel())));
            }
        }

        for(int i = 0; i < numEvents; i++) {
            for(int j = 0; j < fighters.size(); j++) {
                Fighter fighter = fighters.get(j);
                List<Fighter> otherFighters = fighters.stream()
                        .filter(other -> other.getId() != fighter.getId())
                        .toList();

                fighter.update(otherFighters);

                String totalKey = getCsvKey(fighter, null);
                fighterProgCsvData.get(totalKey).add(fighter.getTotalSkillLevel());

                for(Iterator<FighterSkill> it = fighter.getSkillData(); it.hasNext(); ) {
                    FighterSkill skill = it.next();

                    String skillKey = getCsvKey(fighter, skill);
                    fighterProgCsvData.get(skillKey).add(skill.getSkillLevel());
                }
            }

            if(i == 29) {
                double initialSkill = random.nextGaussian(initialSkillMean, initialSkillStdDev);
                Fighter newFighter = createFighter(initNumFighters++, random, initialSkill);

                fighters.add(newFighter);

                String totalKey = getCsvKey(newFighter, null);
                List<Double> newFighterTotalHistory = new ArrayList<>(DoubleStream.generate(() -> 0.0)
                        .limit(30)
                        .boxed().toList());

                newFighterTotalHistory.add(newFighter.getTotalSkillLevel());
                fighterProgCsvData.put(totalKey, newFighterTotalHistory);

                for(Iterator<FighterSkill> it = newFighter.getSkillData(); it.hasNext(); ) {
                    FighterSkill skill = it.next();

                    String skillKey = getCsvKey(newFighter, skill);
                    List<Double> newFighterSkillHistory = new ArrayList<>(DoubleStream.generate(() -> 0.0)
                            .limit(30)
                            .boxed().toList());

                    newFighterSkillHistory.add(skill.getSkillLevel());
                    fighterProgCsvData.put(skillKey, newFighterSkillHistory);
                }
            }
        }

        List<String> csvKeys = fighterProgCsvData.keySet().stream().toList();
        int rows = fighterProgCsvData.get(csvKeys.getFirst()).size();

        StringBuilder outputBuilder = new StringBuilder();

        outputBuilder.append(String.join(",", csvKeys)).append('\n');

        for(int i = 0; i < rows; i++) {
            int finalI = i;
            outputBuilder.append(String.join(",", csvKeys.stream()
                    .map(k -> "%.3f".formatted(fighterProgCsvData.get(k).get(finalI)))
                    .toList())).append('\n');
        }

        if(args.length == 0) {
            System.out.println(outputBuilder);
        }
        else {
            String fileName = args[0];
            File outputFile = new File(fileName);

            try(FileOutputStream outputStream = new FileOutputStream(outputFile)) {
                byte[] contentBytes = outputBuilder.toString().getBytes(StandardCharsets.UTF_8);
                outputStream.write(contentBytes);
            }
            catch(IOException err) {
                System.err.println("Error outputting file: " + err.getLocalizedMessage());
                System.exit(1);
            }
        }
    }

    private static String getCsvKey(Fighter fighter, FighterSkill skill) {
        String skillName = skill != null ? skill.getName() : "Total";
        return "%d:%s".formatted(fighter.getId(), skillName);
    }

    private static Fighter createFighter(int id, Random random, double initialSkill) {
        FighterSkillStateManager stateManager = new FighterSkillStateManager(List.of(
                new FighterNeutralSkillState(1.2),
                new FighterTrendSkillState(0.5, 5.0),
                new FighterTrendSkillState(0.5, -5.0)
        ), 5.0, 2.0);

        return new Fighter(id, random, initialSkill, 30, List.of(
                new GaussianRandomSkillUpdater(0.8, 0.0, 2.0),
                new DirectCompetitionSkillUpdater(0.25),
                new PositionMaintainSkillUpdater(1.5)
        ), stateManager);
    }
}