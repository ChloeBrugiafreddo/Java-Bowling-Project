import java.util.ArrayList;
import java.util.List;

class Frame {
    private List<Roll> rolls;

    public Frame() {
        this.rolls = new ArrayList<Roll>();
    }

    public void addRoll(Roll roll) {
        rolls.add(roll);
    }

    public List<Roll> getRolls() { 
        return rolls; 
    }

    public boolean isStrike() {
        return rolls.size() > 0 && rolls.get(0).isStrike();
    }

    public boolean isSpare() {
        return rolls.size() == 2 &&
               (rolls.get(0).getNbPins() + rolls.get(1).getNbPins() == 10) &&
               !isStrike();
    }

    public boolean isFinished() {
        if (isStrike()) {
            return true;
        }
        return rolls.size() == 2;
    }

    public int getScore() {
        int score = 0;
        for (Roll roll : rolls) score += roll.getNbPins();
        return score;
    }
}