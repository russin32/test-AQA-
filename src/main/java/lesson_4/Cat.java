package lesson_4;

public class Cat extends Animal {
    private static int catCount = 0;
    private boolean isFull;

    public Cat(String name) {
        super(name, 200, 0);
        this.isFull = false;
        catCount++;
    }

    public void eat(Bowl bowl, int amount) {
        if (bowl.getFood() >= amount) {
            bowl.takeFood(amount);
            isFull = true;
            System.out.println(name + " поел(а) и теперь сыт(а)");
        } else {
            System.out.println(name + " не стал(а) есть, так как в миске мало еды");
        }
    }

    public boolean isFull() {
        return isFull;
    }

    public static int getCatCount() {
        return catCount;
    }
}