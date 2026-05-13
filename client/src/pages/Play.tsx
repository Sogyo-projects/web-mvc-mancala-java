import {useMancalaGame} from "../contexts/MancalaGameContext";


function Bowl({player, index, isKalaha = false, disabled}) {
    return (
        <button
            className={`flex items-center justify-center rounded-full border-2 
            ${isKalaha ? 'h-40 w-20' : 'h-20 w-20'} 
            ${disabled ? 'bg-gray-200 cursor-not-allowed' : 'bg-amber-100 hover:bg-amber-200'} 
            border-amber-800 text-2xl font-bold shadow-inner`}>
            {player.pits[index].nrOfStones}
        </button>
    );
}

export const Play = () => {
    const {gameState, setGameState} = useMancalaGame();

    const p1 = gameState.players[0]; // Player 1
    const p2 = gameState.players[1]; // Player 2


    return <>
        <div>
            Player 1: {gameState?.players[0].name}<br/>
            Player 2: {gameState?.players[1].name}
        </div>

        <br></br>
        <div className="bg-amber-900 p-8 rounded-3xl flex items-center gap-4">
        <div>
            <Bowl player={p1} index={0} />
            <Bowl player={p1} index={1} />

            <button><div>{p1.pits[2].nrOfStones}</div></button>
            <button><div>{p1.pits[3].nrOfStones}</div></button>
            <button><div>{p1.pits[4].nrOfStones}</div></button>
            <button><div>{p1.pits[5].nrOfStones}</div></button>
        </div>
        <div>
            <button><div>{p2.pits[6].nrOfStones}</div></button>
            <button><div>{p1.pits[6].nrOfStones}</div></button>
        </div>
        <div>
            <button><div>{p2.pits[0].nrOfStones}</div></button>
            <button><div>{p2.pits[1].nrOfStones}</div></button>
            <button><div>{p2.pits[2].nrOfStones}</div></button>
            <button><div>{p2.pits[3].nrOfStones}</div></button>
            <button><div>{p2.pits[4].nrOfStones}</div></button>
            <button><div>{p2.pits[5].nrOfStones}</div></button>
        </div>
        </div>
    </>
};