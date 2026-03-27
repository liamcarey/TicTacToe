Tic-Tac-Toe AI using Minimax and Alpha-Beta Pruning

## Features
- Human vs AI Tic-Tac-Toe
- AI uses Minimax to play optimally
- Optional Alpha-Beta pruning
- Console-based interface
- Displays number of board positions evaluated by the AI
- Modular Java design using separate classes

---

## AI Concepts Used
- Adversarial Search
- Minimax Algorithm
- Alpha-Beta Pruning
- Game Trees
- State Evaluation

---

## Project Structure
The project contains the following Java files:

- `Main.java`  
  Starts the program

- `Game.java`  
  Controls the main game loop, player turns, and user interaction

- `Board.java`  
  Stores the board, validates moves, checks for winners, and prints the board

- `AIPlayer.java`  
  Implements the Minimax and Alpha-Beta pruning algorithms

---

## How the Program Works
1. The game starts with an empty 3x3 board.
2. The human player enters a row and column number to place `X`.
3. The AI plays as `O`.
4. On the AI’s turn, the program evaluates all possible future moves using Minimax.
5. If Alpha-Beta pruning is enabled, unnecessary branches are skipped.
6. The game continues until:
   - the human wins,
   - the AI wins, or
   - the board is full and the game ends in a draw.

---

## How to Compile and Run

Step 1: Make sure Java JDK is installed
You need the **Java Development Kit (JDK)** installed so that `javac` works.

Step 2: Open terminal in the project folder
Example:
bash
`cd path/to/your/project`

Step 3: Compile the program
`javac Main.java Game.java Board.java AIPlayer.java`

Step 4: Run the program
`java Main`

How to play
Enter the row(1-3) and the column(1-3) of where you want to place
