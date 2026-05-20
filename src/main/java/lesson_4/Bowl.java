package lesson_4;

public class Bowl {
    private int foodAmount;

    public Bowl() {
        this.foodAmount = 0;
    }

    public Bowl(int foodAmount) {
        if (foodAmount >= 0) {
            this.foodAmount = foodAmount;
        } else {
            this.foodAmount = 0;
        }
    }

    public int getFood() {
        return foodAmount;
    }

    public void takeFood(int amount) {
        if (amount <= foodAmount && amount > 0) {
            foodAmount -= amount;
        }
    }

    public void addFood(int amount) {
        if (amount > 0) {
            foodAmount += amount;
            System.out.println("В миску добавили " + amount + " еды. Теперь в миске " + foodAmount + " еды.");
        }
    }

    public void showInfo() {
        System.out.println("В миске " + foodAmount + " еды.");
    }
}