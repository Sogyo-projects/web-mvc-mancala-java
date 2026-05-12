import {useMancalaGame} from "../contexts/MancalaGameContext";

export const Play = () => {
    const {gameState, setGameState} = useMancalaGame();

    if (!gameState) return <div>Loading...</div>;
    const p1 = gameState.players[0]; // Player 1
    const p2 = gameState.players[1]; // Player 2


    return <>
        <div>
            Player 1: {gameState?.players[0].name}<br/>
            Player 2: {gameState?.players[1].name}
        </div>

        <div>
            <div>{p2.pits[6].nrOfStones}</div>
        </div>
        <div>
            <div>{p1.pits[0].nrOfStones}</div>
            <div>{p1.pits[1].nrOfStones}</div>
            <div>{p1.pits[2].nrOfStones}</div>
            <div>{p1.pits[3].nrOfStones}</div>
            <div>{p1.pits[4].nrOfStones}</div>
            <div>{p1.pits[5].nrOfStones}</div>
        </div>
        <div>
            <div>{p1.pits[6].nrOfStones}</div>
        </div>
        <div>
            <div>{p2.pits[0].nrOfStones}</div>
            <div>{p2.pits[1].nrOfStones}</div>
            <div>{p2.pits[2].nrOfStones}</div>
            <div>{p2.pits[3].nrOfStones}</div>
            <div>{p2.pits[4].nrOfStones}</div>
            <div>{p2.pits[5].nrOfStones}</div>
        </div>
    </>
};