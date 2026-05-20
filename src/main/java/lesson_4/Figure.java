package lesson_4;

public interface Figure {
    double getPerimeter();
    double getArea();

    default void printInfo(String name, String fillColor, String borderColor) {
        System.out.println("Фигура: " + name);
        System.out.println("Периметр: " + getPerimeter());
        System.out.println("Площадь: " + getArea());
        System.out.println("Цвет заливки: " + fillColor);
        System.out.println("Цвет границы: " + borderColor);
    }
}
