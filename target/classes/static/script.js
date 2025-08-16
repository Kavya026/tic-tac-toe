let board = Array(9).fill(null);
let currentPlayer = "X";
let player1Name = "";
let player2Name = "";

const winningCombinations = [
    [0,1,2], [3,4,5], [6,7,8],
    [0,3,6], [1,4,7], [2,5,8],
    [0,4,8], [2,4,6]
];

function startGame() {
    player1Name = document.getElementById("player1").value.trim();
    player2Name = document.getElementById("player2").value.trim();

    if (!player1Name || !player2Name) {
        alert("Enter both players' names!");
        return;
    }

    document.querySelector(".player-input").classList.add("hidden");
    document.getElementById("board").classList.remove("hidden");
    document.getElementById("restart").classList.remove("hidden");

    document.querySelectorAll(".cell").forEach(cell => {
        cell.addEventListener("click", handleClick);
        cell.innerText = "";
    });
}

function handleClick(e) {
    const index = e.target.dataset.index;
    if (board[index]) return;

    board[index] = currentPlayer;
    e.target.innerText = currentPlayer;

    const winner = checkWinner();
    if (winner) {
        let winnerName = winner === "X" ? player1Name : player2Name;
        let loserName = winner === "X" ? player2Name : player1Name;
        document.getElementById("winner").innerText = `${winnerName} wins! 🎉`;
        saveResult(winnerName, loserName);
        return;
    }

    if (!board.includes(null)) {
        document.getElementById("winner").innerText = `It's a draw! 🤝`;
        return;
    }

    currentPlayer = currentPlayer === "X" ? "O" : "X";
}

function checkWinner() {
    for (let combo of winningCombinations) {
        const [a,b,c] = combo;
        if (board[a] && board[a] === board[b] && board[a] === board[c]) {
            return board[a];
        }
    }
    return null;
}

function restartGame() {
    board = Array(9).fill(null);
    document.getElementById("winner").innerText = "";
    currentPlayer = "X";
    startGame();
}

function saveResult(winnerName, loserName) {
    fetch("http://localhost:8080/api/results/save", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
            player1: player1Name,
            player2: player2Name,
            winner: winnerName,
            loser: loserName
        })
    })
    .then(res => res.json())
    .then(data => console.log("Result saved:", data))
    .catch(err => console.error("Error:", err));
}
