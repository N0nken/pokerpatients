package psmodel;

import java.util.Scanner;

public class PsUi {
    private final PsLogic psl;

    public PsUi() {
        psl = new PsLogic();
    }

    public void start() {
        psl.initNewGame();
        Scanner scan = new Scanner(System.in);
        while (!psl.isGameOver()) {
            psl.pickNextCard();
            printGame(psl);
            int selectedPile = -1;
            while (selectedPile == -1) {
                String input = scan.next();
                try {
                    selectedPile = Integer.parseInt(input);
                    selectedPile--;
                    if (selectedPile >= PsLogic.GRID_SIZE || selectedPile < 0) {
                        throw new java.util.InputMismatchException("Input must be within 0-" + PsLogic.GRID_SIZE);
                    }
                    if (psl.getPiles().get(selectedPile).getSize() >= PsLogic.GRID_SIZE) {
                        throw new IllegalStateException("Selected pile is full");
                    }
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                    selectedPile = -1;
                }
            }
            psl.addCardToPile(selectedPile);
        }
        printGame(psl);
        System.out.println("Game Over!");
    }

    private void printGame(PsLogic psl) {
        System.out.println(psl);
    }
}
