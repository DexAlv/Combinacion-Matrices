class Shifters2 {
    public static byte[][] rightRows(byte[][] m, int n) {
        int r = m.length;
        int c = m[0].length;

        byte[][] shifted = new byte[r][c];

        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                shifted[i][j] = m[i][(j + i + n) % c];

        return shifted;
    }

    public static byte[][] leftRows(byte[][] m, int n) {
        int r = m.length;
        int c = m[0].length;

        byte[][] shifted = new byte[r][c];

        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                shifted[i][(j + i + n) % c] = m[i][j];

        return shifted;
    }

    static byte[][] upCols(byte[][] m, int n) {
        int r = m.length;
        int c = m[0].length;

        byte[][] shifted = new byte[r][c];

        for (byte j = 0; j < c; j++)
            for (byte i = 0; i < r; i++)
                shifted[i][j] = m[(i + j + n) % r][j];

        return shifted;
    }

    static byte[][] downCols(byte[][] m, int n) {
        int r = m.length;
        int c = m[0].length;

        byte[][] shifted = new byte[r][c];

        for (byte j = 0; j < c; j++)
            for (byte i = 0; i < r; i++)
                shifted[(i + j + n) % r][j] = m[i][j];

        return shifted;
    }
}