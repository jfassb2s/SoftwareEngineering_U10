import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MyPrettyRectangleTest {

    private MyPrettyRectangle left;
    private MyPrettyRectangle middle;
    private MyPrettyRectangle right;
    private MyPrettyRectangle somewhere;

    /*
     * Set-Up Methode ("BeforeEach"), die fuer alle Test-Methoden die Rechtecke gemaeß der Skizze definiert.
     * Wird vor jeder Test-Methode ausgefuehrt.
     *
     */
    //
    @BeforeEach
    public void setUp() throws Exception {
        //
        //     +-----------+   +---+
        //     |         r |   | s |
        // +---+---+---+   |   |   |
        // | l |   | m |   |   |   |
        // |   |   +---+   |   |   |
        // |   |       |   |   |   |
        // +---+-------+   |   +---+
        //     |           |
        //     +-----------+
        //
        // Annahme: 1 Einheit = 1cm
        // MyPrettyRectangle-Konstruktor: MyPrettyRectangle(x1,y1,x2,y2)
        // x1,y1: Punkt links unten
        // x2,y2: Punkt rechts oben

        left = new MyPrettyRectangle(0.0, 1.0, 3.0, 3.0); // l
        middle = new MyPrettyRectangle(2.0, 2.0, 3.0, 3.0); // m
        right = new MyPrettyRectangle(1.0, 0.0, 4.0, 4.0);  // r
        somewhere = new MyPrettyRectangle(5.0, 1.0, 6.0, 4.0); // s

    }

    /*
     * Methode zum Testen einer Methode der Klasse MyPrettyRectangle, welche prueft, ob ein Rechteck
     * ein anderes Rechteck vollstaendig enthaelt. Bitte geben Sie einen vollständigen Test an!
     * (Ergebnis: boolean Wert)
     *
     */
    @Test
    public void testContains() {
        // Erste Tests, um die Korrektheit der Methode contains() zu ueberpruefen
        assertTrue(  right.contains(middle) );
        assertTrue(  right.contains(right) );

        assertFalse(left.contains(right));
        assertFalse(middle.contains(left));
        assertFalse(right.contains(somewhere));
        assertFalse(right.contains(left));
    }

    /*
     * Methode zum Testen einer Methode der Kasse MyPrettyRectangle, welche den Mittelpunkt eines Rechtecks berechnet
     * (Ergebnis: ein Punkt in einem Koordinatensystem)
     *
     */
    @Test
    public void testGetCenter(){
        assertEquals(new MyPoint(1.5, 2.0), left.getCenter());
        assertEquals(new MyPoint(2.5, 2.5), middle.getCenter());
        assertEquals(new MyPoint(2.5, 2.0), right.getCenter());
        assertEquals(new MyPoint(5.5, 2.5), somewhere.getCenter());
    }

    /*
     * Methode zum Testen einer Methode der Klasse MyPrettyRectangle, welche die Flaeche eines Rechtecks berechnet
     * (Ergebnis: Wert in Quadratzentimeter, cm2)
     *
     */

    @Test
    public void testGetArea(){
        assertEquals(6.0, left.getArea(), 0.0001);
        assertEquals(1.0, middle.getArea(), 0.0001);
        assertEquals(12.0, right.getArea(), 0.0001);
        assertEquals(3.0, somewhere.getArea(), 0.0001);
    }



    /*
     * Methode zum Testen einer Methode der Klasse MyPrettyRectangle, welche den Umfang eines Rechtecks berechnet
     * (Ergebnis: Wert in Zentimeter, cm)
     *
     */
    @Test
    public void testGetPerimeter(){
        assertEquals(10.0, left.getPerimeter(), 0.0001);
        assertEquals(4.0, middle.getPerimeter(), 0.0001);
        assertEquals(14.0, right.getPerimeter(), 0.0001);
        assertEquals(8.0, somewhere.getPerimeter(), 0.0001);
    }

    /*
     * Methode zum Testen der Objekt-Identitaet zwischen den MyPrettyRectangle-Objekten
     *
     */
    @Test
    public void testSameIdentity() {
        MyPrettyRectangle other = left;

        assertSame(left, other);
        assertNotSame(left, middle);
        assertNotSame(left, right);
        assertNotSame(left, somewhere);
        assertNotSame(middle, right);

        assertTrue(left.equals(other));
        assertTrue(left.equals(new MyPrettyRectangle(0.0, 1.0, 3.0, 3.0)));
        assertTrue(right.equals(new MyPrettyRectangle(1.0, 0.0, 4.0, 4.0)));

        assertTrue(left == other);
        assertFalse(left == middle);
        assertFalse(left == right);
    }

    /*
     * Methode zum Testen einer statischen Methode einer weiteren Klasse BoundingBoxFactory, die auf Basis eines Arrays von
     * Rechtecken eine Bounding Box berechnet und zurueckliefert.
     *
     * Definition Bounding Box: Eine Bounding Box (deutsch: minimal umgebendes Rechteck, MUR) bezeichnet das
     * kleinstmoegliche achsenparallele Rechteck, das eine vorgegebene Menge von Rechtecken umschliesst.
     *
     */
    @Test
    public void testGetBoundingBox() {
        MyPrettyRectangle[] rect = { middle, right, somewhere };

        MyPrettyRectangle ziel =
                new MyPrettyRectangle(1.0, 0.0, 6.0, 4.0);

        MyPrettyRectangle box = BoundingBoxFactory.createBoundingBox(rect);

        assertNotNull(box);
        assertEquals(ziel, box);
    }

    @Test
    public void testBoundingBoxWithEmptyArray() {
        MyPrettyRectangle[] rect = {};
        MyPrettyRectangle box = BoundingBoxFactory.createBoundingBox(rect);

        assertEquals(new MyPrettyRectangle(0.0, 0.0, 0.0, 0.0), box);
    }


    @Test
    public void testBoundingBoxWithNull() {
        MyPrettyRectangle box = BoundingBoxFactory.createBoundingBox(null);
        assertNull(box);
    }

    @Test
    public void testBoundingBoxWithTenNonOverlappingRectangles() {
        MyPrettyRectangle[] rects = new MyPrettyRectangle[10];
        for (int i = 0; i < 10; i++) {
            rects[i] = new MyPrettyRectangle(i * 2, i * 2, i * 2 + 1, i * 2 + 1);
        }

        MyPrettyRectangle box = BoundingBoxFactory.createBoundingBox(rects);

        assertEquals(new MyPrettyRectangle(0.0, 0.0, 19.0, 19.0), box);

        /*
         * Prompt:
         * "Generate a JUnit 5 test for a bounding box with 10 non-overlapping rectangles"
         * Tool: GitHub Copilot
         * LLM: GPT-4
         */
    }
}
