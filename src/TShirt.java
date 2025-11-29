public class TShirt extends Clothes implements MenClothing, WomenClothing {

    public TShirt(ClothingSize size, double price, String color) {
        super(size, price, color);
    }

    @Override
    public void dressMan() {
        System.out.println("Мужчина надел футболку");
    }

    @Override
    public void dressWomen() {
        System.out.println("Женщина надела футболку");
    }

    @Override
    public void displayInfo() {
        System.out.println("Футболка: размер " + size + " (" + size.getEuroSize() +
                "), цвет " + color + ", цена " + price + " руб.");
    }
}