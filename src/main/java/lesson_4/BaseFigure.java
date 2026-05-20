package lesson_4;

public abstract class BaseFigure implements  Figure {
    protected String fillColor;
    protected String borderColor;

    public BaseFigure(String fillColor, String borderColor) {
        this.fillColor = fillColor;
        this.borderColor = borderColor;
    }

    public void printInfo(String name) {
        printInfo(name, fillColor, borderColor);
    }
}
