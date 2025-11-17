/*
 * How the program works:
 * 
 * The key recursive method is the printDiamond method.
 * 
 * The first printRow call prints the top row of the diamond, a full line of stars.
 * Afterwards, an if statement as a base case to stop when row reaches 0.
 * Next is the printDiamond recursive method, which calls itself, moving down the diamond.
 * The parts of the diamond are LEFT STARS | SPACES | CENTER STARS | SPACES | RIGHT STARS which are what are being manipulated.
 * After that ends, the program uses the upper halfs rows to print the bottom half of the diamond, finishing it off.
 */


public class RecursiveDiamond {
    
    public static void main(String[] args) {
        int maxRow = 11;

        printDiamond(maxRow, maxRow);
    }

    public static void printDiamond(int row, int maxRow) {
    // Prints current row
    printRow(row, maxRow);

    if (row == 0) return;

    // Recursive call for next row, subtracts
    printDiamond(row - 1, maxRow);

    printRow(row, maxRow);
    }

    public static void printRow(int row, int maxRow) {
        if (row == maxRow) {
            printChars('*', (maxRow * 2) + 3);
            System.out.println();
            return;
        }

        if (row == maxRow - 1) {
            int stars = maxRow;
            printChars('*', stars);
            printChars(' ', 3);
            printChars('*', stars);
            System.out.println();
            return;
        }

        int outerStars = row + 1;
        int innerSpaces = 2;
        int centerStars = (maxRow - (row + 1)) * 2 - 1;

        // Left asterisks
        printChars('*', outerStars);
        // Mid spaces
        printChars(' ', innerSpaces);

        // Middle asterisks
        printChars('*', centerStars);

        // Mid spaces
        printChars(' ', innerSpaces);
        // Right asterisks
        printChars('*', outerStars);

        System.out.println();

    }

    public static void printChars(char c, int count) {
        for (int i = 0; i < count; i++) {
            System.out.print(c);
        }
    }
}

