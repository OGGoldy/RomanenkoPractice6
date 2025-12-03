public class Romanenko4 {
    public static void main(String[] args) {
        System.out.println("Таблиця sin від 0° до 90° (крок 1°). По 10 значень в рядку.");
        int countInRow = 0;
        for (int deg = 0; deg <= 90; deg++) {
            double rad = Math.toRadians(deg);
            double s = Math.sin(rad);
            System.out.printf("%3d°: %.6f\t", deg, s);
            countInRow++;
            if (countInRow == 10) {
                System.out.println();
                countInRow = 0;
            }
        }
        if (countInRow != 0) System.out.println();
    }
}
