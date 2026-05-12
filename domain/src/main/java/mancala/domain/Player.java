package mancala.domain;

public class Player {
    private final Player opponent;
    private boolean hasTurn;
    private int score;
    String name;

    Player(String[] playerNames) {
        this.opponent = new Player(playerNames, this);
        this.hasTurn = true;
        this.name = playerNames[0];
    }

    Player(String[] playerNames, Player opponent)
    {
        this.opponent = opponent;
        this.name = playerNames[1];
    }

    protected void switchTurn() {
        if (hasTurn || !opponent.getHasTurn()) { // can only use this method to end your turn, or take turn when the opponent just ended his turn
            hasTurn = !hasTurn;

            if (!opponent.getHasTurn()) {
                opponent.switchTurn();
            }
        }
    }

    protected void receiveScore(int score) {
        this.score = score;
    }

    protected Player getOpponent() { return this.opponent;}
    protected boolean getHasTurn() {
        return hasTurn;
    }
    public int getScore() {return this.score;}
}