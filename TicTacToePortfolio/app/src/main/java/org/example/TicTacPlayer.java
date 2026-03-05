package org.example;
import java.util.ArrayList;
public class TicTacPlayer {
    private char playerChar;
    private ArrayList<Character> playerSlots = new ArrayList<>();

    public TicTacPlayer(char playerchar) {
        playerChar = playerchar;
    }

    public char returnPlayerChar() {
        return playerChar;
    }

    public ArrayList<Character> returnPlayerSlots() {
        return playerSlots;
    }


    public void addSlot(char slot) {
        playerSlots.add(slot);
    }

    public boolean checkForWin() {
        if (playerSlots.contains('1') && playerSlots.contains('2') && playerSlots.contains('3')) {
            return true;
        }else if (playerSlots.contains('4') && playerSlots.contains('5') && playerSlots.contains('6')) {
            return true;
        }else if (playerSlots.contains('7') && playerSlots.contains('8') && playerSlots.contains('9')) {
            return true;
        }else if (playerSlots.contains('1') && playerSlots.contains('4') && playerSlots.contains('7')) {
            return true;
        }else if (playerSlots.contains('2') && playerSlots.contains('5') && playerSlots.contains('8')) {
            return true;
        }else if (playerSlots.contains('3') && playerSlots.contains('6') && playerSlots.contains('9')) {
            return true;
        }else if (playerSlots.contains('1') && playerSlots.contains('5') && playerSlots.contains('9')) {
            return true;
        }else if (playerSlots.contains('1') && playerSlots.contains('5') && playerSlots.contains('9')) {
            return true;
        }else if (playerSlots.contains('3') && playerSlots.contains('5') && playerSlots.contains('7')) {
            return true;
        }
        return false;
    }

    public void resetCharacter() {
        playerSlots.clear();
    }
}
