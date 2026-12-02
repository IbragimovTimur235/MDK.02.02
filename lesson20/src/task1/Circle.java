package task1;

class Circle {
    private int centerX;
    private int centerY;
    private int radius;



    public Circle(int centerX, int centerY, int radius) {
        this.centerX = centerX;
        this.centerY = centerY;
        this.radius = radius;
    }

    public int getRadius() {
        return radius;
    }

    @Override
    public String toString() {
        return "Радиус окружности: " + radius
                + ", координаты: "
                + centerX
                + ", "
                + centerY;
    }
    public int getCenterY() {
        return centerY;
    }

    public int getCenterX() {
        return centerX;
    }
}


