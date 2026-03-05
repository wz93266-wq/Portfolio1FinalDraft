package org.example;

import java.util.ArrayList;

public class TicTacGrid {
    private ArrayList<Character> tileChars = new ArrayList<>();

    public TicTacGrid() {
        tileChars.add('1');
        tileChars.add('2');
        tileChars.add('3');
        tileChars.add('4');
        tileChars.add('5');
        tileChars.add('6');
        tileChars.add('7');
        tileChars.add('8');
        tileChars.add('9');
    }

    public void printGraph() {


        for (int i = 0; i < tileChars.size(); i++) {
            char printedChar = tileChars.get(i);
            System.out.print(" " + printedChar + " ");

            if ((i + 1) % 3 != 0) {
                System.out.print("|");
            }else if (i < 6) {
                System.out.println();
                System.out.println("-----------");
            }
            
        }
    }

    public boolean isGridAllTaken() {
        boolean gridFilled = true;
        for (int i = 0; i < tileChars.size(); i++) {
            char currentChar = tileChars.get(i);
            if (currentChar != 'X' && currentChar != 'O') {
                gridFilled = false;
            }
        }
        return gridFilled;
    }

    public void resetGrid(TicTacPlayer player1, TicTacPlayer player2) {
        tileChars.clear();
        player1.resetCharacter();
        player2.resetCharacter();

        tileChars.add('1');
        tileChars.add('2');
        tileChars.add('3');
        tileChars.add('4');
        tileChars.add('5');
        tileChars.add('6');
        tileChars.add('7');
        tileChars.add('8');
        tileChars.add('9');
    }

    public boolean placeTile(TicTacPlayer currentPlayer,TicTacPlayer opposingPlayer ,int tileNum) {
        char currentPlayerChar = currentPlayer.returnPlayerChar();
        char opposingPlayerChar = opposingPlayer.returnPlayerChar();
        char currentTile = tileChars.get(tileNum - 1);

        if (isGridAllTaken() == true) {
            System.out.println("Grid is all taken up. Resetting...");
            resetGrid(currentPlayer,opposingPlayer);
            return false;
        }

        if (currentTile == opposingPlayerChar) {
            System.out.println("Your opponent already has it.");
            return false;
        }

        if (currentTile == currentPlayerChar) {
            System.out.println("You already have it.");
            return false;
        }

        currentPlayer.addSlot(currentTile);
        tileChars.set(tileNum - 1,currentPlayerChar);;
        return true;
    }

    public boolean isGameOver(TicTacPlayer playerX, TicTacPlayer playerO) {
        boolean didXWin = playerX.checkForWin();
        boolean didOWin = playerO.checkForWin();

        if (didXWin == true) {
            System.out.println("X has won!");
            resetGrid(playerX,playerO);
            return true;
        }else if (didOWin == true) {
            System.out.println("O has won!");
            resetGrid(playerX,playerO);
            return true;
        }else if (isGridAllTaken() == true) {
            System.out.println("Slots all taken!");
            resetGrid(playerX,playerO);
            return true;
        }
        return false;
    }
}
