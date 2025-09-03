import java.util.List;
import java.util.Random;
import java.util.Scanner;

class Ui {
    private Controller controller;
    private Scanner scanner;
    private Random random;

    public Ui(Controller controller) {
        this.controller = controller;
        this.scanner = new Scanner(System.in);
        this.random = new Random();
    }

    public void addRoll() {
        System.out.print("Appuie sur 'r' pour lancer : ");
        String input = scanner.nextLine().trim().toLowerCase();
        if (!input.equals("r")) {
            return;
        }

        Frame frame = controller.getCurrentFrame();
        int pinsRemains = 10;
        if (frame.getRolls().size() == 1 && !frame.isStrike()) {
            pinsRemains = 10 - frame.getRolls().get(0).getNbPins();
        }

        int nbPins = random.nextInt(pinsRemains + 1);
        controller.addRoll(nbPins);
        System.out.println("Fallen Pins : " + nbPins);
    }

    public void displayScore() {
        List<Frame> frames = controller.getGame().getFrames();
        String top = "\n";
        String bottom = "\n";
        int cumul = 0;

        for (int i = 0; i < 10; i++) {
            if (i < frames.size()) {
                Frame frame = frames.get(i);
                String firstRoll = (frame.getRolls().size() > 0) ? frame.getRolls().get(0).toString() : " ";
                String secondRoll = " ";
                if (frame.getRolls().size() > 1) {
                    if (frame.isSpare()) {
                        secondRoll = "/";
                    }
                    else {
                        secondRoll = frame.getRolls().get(1).toString();
                    }
                }
                top = top + "| " + firstRoll + " " + secondRoll + " ";
                if (frame.isFinished()) {
                    cumul += frame.getScore();
                    bottom = bottom + "| " + cumul + " ";
                } else {
                    bottom = bottom + "|   ";
                }
            } else {
                top = top + "|     ";
                bottom = bottom + "|   ";
            }
        }
        top = top + "|";
        bottom = bottom + "|";
        System.out.println(top);
        System.out.println(bottom);
    }
}