package mancala.api.controllers;

import mancala.domain.exceptions.BowlIsEmptyException;
import mancala.domain.exceptions.BowlNotOwnedException;
import mancala.domain.exceptions.InvalidPitNumberException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import mancala.domain.*;
import mancala.persistence.*;

import jakarta.servlet.http.*;
import jakarta.ws.rs.core.*;
import mancala.api.models.*;
import mancala.domain.IMancalaFactory;
import mancala.persistence.IMancalaRepository;

public class MancalaControllerTest {

    private MancalaController controller;
    private HttpSession session;
    private String gameId;

    @BeforeEach
    public void setUp() {
        createMockSession();
        createController();
    }

    @Test
    public void startingMancalaIsAllowed() {
        var response = executeStartRequest();

        assertEquals(200, response.getStatus());
    }

    @Test
    public void startingMancalaReturnsAGameWithoutAWinner() {
        var response = executeStartRequest();
        var responseBody = (MancalaDTO) response.getEntity();
        var gameState = responseBody.getGameStatus();

        assertFalse(gameState.getEndOfGame());
        assertNull(gameState.getWinner());
    }

    @Test
    public void startingMancalaReturnsThePlayerData() {
        var response = executeStartRequest();
        var responseBody = (MancalaDTO) response.getEntity();
        var players = responseBody.getPlayers();

        assertEquals(2, players.length);
        assertEquals("Mario", players[0].getName());
        assertEquals("Luigi", players[1].getName());
    }

    @Test
    public void startingMancalaReturnsThePits() {
        var response = executeStartRequest();
        var responseBody = (MancalaDTO) response.getEntity();
        var players = responseBody.getPlayers();

        assertEquals(7, players[0].getPits().length);
        assertEquals(0, players[0].getPits()[0].getIndex());
        assertEquals(7, players[1].getPits().length);
        assertEquals(7, players[1].getPits()[0].getIndex());
    }

    @Test
    public void startingMancalaSavesAGameId() {
        executeStartRequest();

        assertNotNull(gameId);
    }

    @Test
    public void playingABowlIsAllowed() throws BowlIsEmptyException, BowlNotOwnedException, InvalidPitNumberException {
        executeStartRequest();
        var response = executePlayRequest(1);

        assertEquals(200, response.getStatus());
    }

    @Test
    public void playingABowlYieldsAnUpdatedGameState() throws BowlIsEmptyException, BowlNotOwnedException, InvalidPitNumberException {
        executeStartRequest();
        var response = executePlayRequest(1);
        var responseBody = (MancalaDTO) response.getEntity();
        var player1Pits = responseBody.getPlayers()[0].getPits();

        assertEquals(0, player1Pits[0].getNrOfStones());
        assertEquals(5, player1Pits[1].getNrOfStones());
        assertEquals(5, player1Pits[2].getNrOfStones());
        assertEquals(5, player1Pits[3].getNrOfStones());
        assertEquals(5, player1Pits[4].getNrOfStones());
        assertEquals(4, player1Pits[5].getNrOfStones());
    }

    @Test
    public void doingMultipleMovesIsAllowed() throws BowlIsEmptyException, BowlNotOwnedException, InvalidPitNumberException {
        executeStartRequest();
        executePlayRequest(1);
        var response = executePlayRequest(6);

        assertEquals(200, response.getStatus());
    }

    private void createController() {
        IMancalaFactory factory = new MancalaFactory();
        IMancalaRepository repository = new MancalaRepository();
        controller = new MancalaController(factory, repository);
    }

    private void createMockSession() {
        session = mock(HttpSession.class);
        doAnswer(invocation -> {
            if (invocation.getArgument(0).equals("gameId")) {
                gameId = invocation.getArgument(1);
            }
            return null;
        }).when(session).setAttribute(any(String.class), any(String.class));
        when(session.getAttribute("gameId")).thenAnswer(invocation -> gameId);
    }

    private Response executeStartRequest() {
        var request = mock(HttpServletRequest.class);
        when(request.getSession(any(Boolean.class))).thenReturn(session);
        return controller.start(request, startInput("Mario", "Luigi"));
    }

    private Response executePlayRequest(int indexToPlay) throws BowlIsEmptyException, BowlNotOwnedException, InvalidPitNumberException {
        var request = mock(HttpServletRequest.class);
        when(request.getSession(any(Boolean.class))).thenReturn(session);
        return controller.play(request, playInput(indexToPlay));
    }

    private StartInputDTO startInput(String player1, String player2) {
        var input = new StartInputDTO();
        input.setPlayer1(player1);
        input.setPlayer2(player2);
        return input;
    }

    private PlayInputDTO playInput(int indexToPlay) {
        var input = new PlayInputDTO();
        input.setIndexToPlay(indexToPlay);
        return input;
    }
}