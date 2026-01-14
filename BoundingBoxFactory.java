public class BoundingBoxFactory {

    /**
     * Berechnet die minimale achsenparallele Bounding Box für ein Array von MyPrettyRectangle.
     *
     * Regeln:
     * - Übergabe == null        -> Rückgabe: null
     * - Leeres Array           -> Rückgabe: neues "Null-Rechteck" (0,0,0,0)
     * - Sonst                 -> kleinstes umschließendes Rechteck
     */
    public static MyPrettyRectangle createBoundingBox(MyPrettyRectangle[] rects) {

        // Fall 1: NULL-Übergabe
        if (rects == null) {
            return null;
        }

        // Fall 2: Leeres Array
        if (rects.length == 0) {
            return new MyPrettyRectangle(0, 0, 0, 0);
        }

        // Initialisierung mit dem ersten Rechteck
        double minX = rects[0].getX1();
        double minY = rects[0].getY1();
        double maxX = rects[0].getX2();
        double maxY = rects[0].getY2();

        // Über alle Rechtecke iterieren
        for (int i = 1; i < rects.length; i++) {
            MyPrettyRectangle r = rects[i];

            if (r.getX1() < minX) minX = r.getX1();
            if (r.getY1() < minY) minY = r.getY1();
            if (r.getX2() > maxX) maxX = r.getX2();
            if (r.getY2() > maxY) maxY = r.getY2();
        }

        return new MyPrettyRectangle(minX, minY, maxX, maxY);
    }
}
