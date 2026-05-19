public class Main {
    public static void main(String[] args) {
        Product[] productsArray = new Product[5];

        productsArray[0] = new Product("Samsung S25 Ultra", "01.02.2025", "Samsung Corp.", "Korea", 5599, true);
        productsArray[1] = new Product("iPhone 16 Pro", "15.03.2025", "Apple Inc.", "USA", 5999, false);
        productsArray[2] = new Product("Xiaomi 14", "10.01.2025", "Xiaomi Corp.", "China", 3999, true);
        productsArray[3] = new Product("Google Pixel 9", "20.02.2025", "Google LLC", "USA", 4999, false);
        productsArray[4] = new Product("OnePlus 12", "05.03.2025", "OnePlus", "China", 4499, true);

        System.out.println("=== СПИСОК ТОВАРОВ ===");
        for (int i = 0; i < productsArray.length; i++) {
            System.out.println("\nТовар " + (i + 1) + ":");
            productsArray[i].showInfo();
        }

        Park park = new Park("Центральный парк", "Москва");
        Park.Attraction rollerCoaster = park.new Attraction("Американские горки", "10:00 - 22:00", 500);
        Park.Attraction ferrisWheel = park.new Attraction("Колесо обозрения", "10:00 - 23:00", 350);

        System.out.println("\n=== ИНФОРМАЦИЯ О ПАРКЕ ===");
        park.showInfo();

        System.out.println("\n=== АТТРАКЦИОНЫ ===");
        rollerCoaster.showInfo();
        ferrisWheel.showInfo();
    }
}