package com.example.tictactoe12g2025;

public class GameModule {

    public static final int xWin = 0;
    public static final int oWin = 1;
    public static final int noWin = 2;   // המשחק עדיין נמשך
    public static final int draw = 3;    // לוח מלא בלי מנצח

    /**
     * בודקת את מצב הלוח.
     * @param arr מטריצת תאים (3x3)
     * @return xWin (0) / oWin (1) / noWin (2) / draw (3)
     */
    public int isWin(Cell[][] arr)
    {
        if (arr == null || arr.length == 0 || arr[0] == null) return noWin;

        int n = arr.length;
        int m = arr[0].length;

        // שורות
        for (int i = 0; i < n; i++) {
            if (!arr[i][0].isEmpty()
                    && arr[i][0].getVal() == arr[i][1].getVal()
                    && arr[i][0].getVal() == arr[i][2].getVal()) {
                return arr[i][0].getVal();
            }
        }

        // עמודות
        for (int j = 0; j < m; j++) {
            if (!arr[0][j].isEmpty()
                    && arr[0][j].getVal() == arr[1][j].getVal()
                    && arr[0][j].getVal() == arr[2][j].getVal()) {
                return arr[0][j].getVal();
            }
        }

        // אלכסונים
        if (!arr[0][0].isEmpty()
                && arr[0][0].getVal() == arr[1][1].getVal()
                && arr[0][0].getVal() == arr[2][2].getVal()) {
            return arr[0][0].getVal();
        }

        if (!arr[0][2].isEmpty()
                && arr[0][2].getVal() == arr[1][1].getVal()
                && arr[0][2].getVal() == arr[2][0].getVal()) {
            return arr[0][2].getVal();
        }

        // אין מנצח — האם יש עוד תאים ריקים?
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (arr[i][j].isEmpty()) {
                    return noWin; // המשחק עדיין נמשך
                }
            }
        }

        // לוח מלא ואין מנצח → תיקו
        return draw;
    }
}
