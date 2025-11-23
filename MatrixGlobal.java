import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Set;
import java.util.HashSet;

public class MatrixGlobal {

    public static void main(String[] args) {

        byte[][] m = {
                { 1, 2, 3, 4 },
                { 5, 6, 7, 8 },
                { 9, 10, 11, 12 },
                { 13, 14, 15, 16 }
        };

        Set<String> globalSet = new HashSet<>();

        String[][] pairs = {
                { "R", "D" },
                { "R", "U" },
                { "L", "D" },
                { "L", "U" },
                { "U", "R" },
                { "U", "L" },
                { "D", "R" },
                { "D", "L" }
        };

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("matrices.txt"))) {

            for (String[] pair : pairs) {

                String op1 = pair[0];
                String op2 = pair[1];

                for (int n1 = 0; n1 < 4; n1++) {
                    for (int n2 = 0; n2 < 4; n2++) {

                        byte[][] r1 = apply(op1, m, n1);
                        byte[][] r2 = apply(op2, r1, n2);

                        String key = matrixToString(r2);
                        globalSet.add(key);

                        writer.write("=== " + opName(op1) + " n=" + n1 + " → " + opName(op2) + " n=" + n2 + " ===\n");
                        writeMatrix(r2, writer);
                        writer.write("\n");
                    }
                }
            }

            writer.write("TOTAL DE MATRICES DISTINTAS GENERADAS: " + globalSet.size() + "\n");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    static byte[][] apply(String op, byte[][] m, int n) {
        switch (op) {
            case "R":
                return Shifters2.rightRows(m, n);
            case "L":
                return Shifters2.leftRows(m, n);
            case "U":
                return Shifters2.upCols(m, n);
            case "D":
                return Shifters2.downCols(m, n);
        }
        throw new IllegalArgumentException("Operación desconocida: " + op);
    }

    static String matrixToString(byte[][] m) {
        StringBuilder sb = new StringBuilder();
        for (byte[] row : m) {
            for (byte x : row)
                sb.append(x).append(",");
            sb.append(";");
        }
        return sb.toString();

    }

    static void writeMatrix(byte[][] m, BufferedWriter writer) throws IOException {
        for (byte[] row : m) {
            for (byte x : row) {
                writer.write(x + " ");
            }
            writer.write("\n");
        }
    }

    static String opName(String op) {
        switch (op) {
            case "R":
                return "Derecha";
            case "L":
                return "Izquierda";
            case "U":
                return "Arriba";
            case "D":
                return "Abajo";
        }
        return op;
    }
}
