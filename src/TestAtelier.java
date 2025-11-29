public class TestAtelier {
    public static void main(String[] args) {
        Clothes[] clothes = {
                new TShirt(ClothingSize.M, 1500, "Синий"),
                new Pants(ClothingSize.L, 3000, "Черный"),
                new Skirt(ClothingSize.S, 2000, "Красный"),
                new Tie(ClothingSize.M, 800, "Зеленый")
        };

        Atelier atelier = new Atelier();

        atelier.dressWomen(clothes);

        System.out.println("\n" + "=".repeat(30) + "\n");

        atelier.dressMan(clothes);

        System.out.println("\n" + "=".repeat(30) + "\n");

        System.out.println("Информация о размерах одежды:");
        for (ClothingSize size : ClothingSize.values()) {
            System.out.println(size + " (" + size.getEuroSize() +
                    ") - " + size.getDescription());
        }
    }
}