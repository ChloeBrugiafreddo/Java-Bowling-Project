import java.util.ArrayList;
import java.util.List;

class Game {
    private List<Frame> frames;

    public Game() {
        frames = new ArrayList<Frame>();
    }

    public void addFrame(Frame frame) { 
        frames.add(frame); 
    }

    public List<Frame> getFrames() { 
        return frames; 
    }

    public int getScore() {
        int score = 0;
        for (Frame frame : frames) score += frame.getScore();
        return score;
    }

    public boolean isFinished() {
        return frames.size() == 10 && frames.get(9).isFinished();
    }
}