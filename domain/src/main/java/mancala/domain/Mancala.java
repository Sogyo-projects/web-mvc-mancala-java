package mancala.domain;

import mancala.domain.exceptions.BowlIsEmptyException;
import mancala.domain.exceptions.BowlNotOwnedException;
import mancala.domain.exceptions.InvalidPitNumberException;

public class Mancala implements IMancala{
    Bowl rootbowl;
    String[] playerNames;
    int[] customBoard;

    ///// Constructors /////
    public Mancala() {
        this(new String[]{"One", "Two"}, new int[]{4, 4, 4, 4, 4, 4, 0, 4, 4, 4, 4, 4, 4, 0});
    }
    public Mancala(String[] playerNames) {
        this(playerNames, new int[]{4, 4, 4, 4, 4, 4, 0, 4, 4, 4, 4, 4, 4, 0});
    }
    public Mancala(String[] playerNames, int[] customBoard) {
        this.customBoard = customBoard;
        this.playerNames = playerNames;
        rootbowl = new Bowl(playerNames, customBoard);
    }

    @Override
    public void playPit(int count) throws BowlIsEmptyException, BowlNotOwnedException, InvalidPitNumberException {
        if (!(count > 0 && count < 7)) {
            throw new InvalidPitNumberException("Invalid pit number. Provide a number between 1 and 6.");
        }

        if (!rootbowl.getOwner().getHasTurn()) {
            count = count - 1 + 7;
        } else {
            count--;
        }

        rootbowl.play(count);

        if (this.checkGameIsOver()) {
            this.cleanUp();
        }
    }

    @Override
    public boolean isEndOfGame() {
        return rootbowl.checkGameIsOver();
    }

    private void cleanUp() {
        rootbowl.initiateCleanUp();
    }

    public void reset() {
        rootbowl = new Bowl(playerNames, customBoard);
    }

    public int getActivePlayer() {
        return rootbowl.owner.getHasTurn() ? 1 : 2;
    }

    public int[] getScores() {
        return new int[]{getBoardState()[6], getBoardState()[13]};
    }

    @Override
    public Winner getWinner() {
        if (getBoardState()[6] + getBoardState()[13] == 48) {
            if (getBoardState()[6] == getBoardState()[13]) {
                return Winner.DRAW;
            } else {
                return getBoardState()[6] > getBoardState()[13] ?
                        Winner.PLAYER_1 : Winner.PLAYER_2;
            }
        } else {
            return Winner.NO_ONE;
        }
    }

    @Override
    public int getStonesForPit(int index) {
        return rootbowl.getNeighbour(index).getAmount();
    }

    public int[] getBoardState() {
        return new int[]{
                rootbowl.getNeighbour(0).getAmount(),
                rootbowl.getNeighbour(1).getAmount(),
                rootbowl.getNeighbour(2).getAmount(),
                rootbowl.getNeighbour(3).getAmount(),
                rootbowl.getNeighbour(4).getAmount(),
                rootbowl.getNeighbour(5).getAmount(),
                rootbowl.getNeighbour(6).getAmount(),
                rootbowl.getNeighbour(7).getAmount(),
                rootbowl.getNeighbour(8).getAmount(),
                rootbowl.getNeighbour(9).getAmount(),
                rootbowl.getNeighbour(10).getAmount(),
                rootbowl.getNeighbour(11).getAmount(),
                rootbowl.getNeighbour(12).getAmount(),
                rootbowl.getNeighbour(13).getAmount()
        };
    }

    @Override
    public String getNameOfPlayerOne() {
        return playerNames[0];
    }

    @Override
    public String getNameOfPlayerTwo() {
        return playerNames[1];
    }

    @Override
    public boolean isPlayersTurn(String name) {
        return rootbowl.owner.name.equals(name) ?
                rootbowl.owner.getHasTurn() : rootbowl.owner.getOpponent().getHasTurn();
    }
}