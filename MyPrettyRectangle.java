public class MyPrettyRectangle {
    // x1,y1: Punkt links unten
    // x2,y2: Punkt rechts oben
    private double x1;
    private double y1;
    private double x2;
    private double y2;

    public MyPrettyRectangle(double x1, double y1, double x2, double y2) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
    }

    public double getX1() {
        return x1;
    }

    public double getY1() {
        return y1;
    }

    public double getX2() {
        return x2;
    }

    public double getY2() {
        return y2;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        MyPrettyRectangle other = (MyPrettyRectangle) obj;
        return Double.compare(other.x1, x1) == 0 &&
                Double.compare(other.y1, y1) == 0 &&
                Double.compare(other.x2, x2) == 0 &&
                Double.compare(other.y2, y2) == 0;
    }

    public boolean contains(MyPrettyRectangle other) {
        return other.x1 >= this.x1 && other.x2 <= this.x2 && other.y1 >= this.y1 && other.y2 <= this.y2;
    }

    public MyPoint getCenter() {
        double dirX = this.x2 - this.x1;
        double dirY = this.y2 - this.y1;
        return new MyPoint(this.x1 + dirX * 0.5, this.y1 + dirY * 0.5);
    }

    double getArea() {
        double lenX = this.x2 - this.x1;
        double lenY = this.y2 - this.y1;
        return lenX * lenY;
    }

    double getPerimeter() {
        double lenX = this.x2 - this.x1;
        double lenY = this.y2 - this.y1;
        return (lenX + lenY) * 2;
    }
}
