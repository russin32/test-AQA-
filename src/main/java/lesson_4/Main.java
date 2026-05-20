package lesson_4;

public class Main {
    public static void main(String[] args) {
        System.out.println("ЗАДАНИЕ 1");

        Dog bobik = new Dog("Бобик");
        Dog rex = new Dog("Рекс");
        Cat murka = new Cat("Мурка");
        Cat barsik = new Cat("Барсик");
        Cat tom = new Cat("Том");

        bobik.run(150);
        bobik.run(600);
        bobik.swim(5);
        bobik.swim(15);

        murka.run(150);
        murka.run(250);
        murka.swim(5);

        System.out.println("\nПодсчёт животных");
        System.out.println("Всего животных: " + Animal.getAnimalCount());
        System.out.println("Собак: " + Dog.getDogCount());
        System.out.println("Котов: " + Cat.getCatCount());

        System.out.println("\nКормление котов");
        Bowl bowl = new Bowl(30);
        bowl.showInfo();

        Cat[] cats = {murka, barsik, tom};

        for (Cat cat : cats) {
            cat.eat(bowl, 15);
        }

        System.out.println("\nСытость котов");
        for (Cat cat : cats) {
            System.out.println(cat.name + ": " + (cat.isFull() ? "сыт" : "голоден"));
        }

        bowl.addFood(20);
        bowl.showInfo();

        for (Cat cat : cats) {
            if (!cat.isFull()) {
                cat.eat(bowl, 15);
            }
        }

        System.out.println("\nИтоговая сытость котов");
        for (Cat cat : cats) {
            System.out.println(cat.name + ": " + (cat.isFull() ? "сыт" : "голоден"));
        }

        System.out.println("\nЗАДАНИЕ 2");

        Circle circle = new Circle(5, "Красный", "Черный");
        Rectangle rectangle = new Rectangle(4, 6, "Синий", "Белый");
        Triangle triangle = new Triangle(3, 4, 5, "Зеленый", "Желтый");

        circle.printInfo();
        rectangle.printInfo();
        triangle.printInfo();
    }
}