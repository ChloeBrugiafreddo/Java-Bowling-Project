import java.util.Scanner;

public class Launcher {
    public static void main(String[] args) {
        boolean reStart = true;
        Scanner scanner = new Scanner(System.in);

        while (reStart) {
            Controller controller = new Controller();
            Ui ui = new Ui(controller);

            System.out.println("Bowling Game");
            while (!controller.getGame().isFinished()) {
                ui.addRoll();
                ui.displayScore();
            }
            System.out.println("Game over! Final score: " + controller.getGame().getScore());

            System.out.print("Re start ? (o/n) : ");
            String stm = scanner.nextLine().trim().toLowerCase();
            reStart = stm.equals("o");
        }

        scanner.close();
    }
}