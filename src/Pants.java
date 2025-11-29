public class Pants extends Clothes implements MenClothing, WomenClothing {

    public Pants(ClothingSize size, double price, String color) {
        super(size, price, color);
    }

    @Override
    public void dressMan() {
        System.out.println("Мужчина надел штаны");
    }

    @Override
    public void dressWomen() {
        System.out.println("Женщина надела штаны");
    }

    @Override
    public void displayInfo() {
        System.out.println("Штаны: размер " + size + " (" + size.getEuroSize() +
                "), цвет " + color + ", цена " + price + " руб.");
    }
}