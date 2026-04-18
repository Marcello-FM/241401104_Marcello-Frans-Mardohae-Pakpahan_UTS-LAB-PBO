package jawaban3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LotreBoard game = new LotreBoard();
        boolean isPlaying = true;

        System.out.println("Welcome to E-Lottery Gosok");
        game.displayBoard();

        while (isPlaying) {
            System.out.print("\nMasukkan tebakan anda (baris dan kolom) : ");
            int row = scanner.nextInt();
            int col = scanner.nextInt();

            boolean isSafe = game.guess(row, col);

            if (!isSafe) {
                System.out.println("BOOM! Anda menemukan bom! Permainan berakhir.");
                game.displayBoard();
                isPlaying = false;
            } else {
                game.displayBoard();
                if (game.isGameOver()) {
                    System.out.println("Selamat anda menang");
                    isPlaying = false;
                }
            }
        }

        scanner.close();
    }
}