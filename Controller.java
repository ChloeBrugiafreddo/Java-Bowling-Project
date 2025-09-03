class Controller {
    private Game game;
    private Frame currentFrame;

    public Controller() {
        game = new Game();
        currentFrame = new Frame();
        game.addFrame(currentFrame);
    }

    public Frame getCurrentFrame() {
        return currentFrame;
    }

    public Game getGame() {
        return game;
    }

    public void addRoll(int nbPins) {
        if (currentFrame.isFinished() && !game.isFinished()) {
            currentFrame = new Frame();
            game.addFrame(currentFrame);
        }
        currentFrame.addRoll(new Roll(nbPins));
    }
}
