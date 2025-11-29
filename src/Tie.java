public class Tie extends Clothes implements MenClothing {

    public Tie(ClothingSize size, double price, String color) {
        super(size, price, color);
    }

    @Override
    public void dressMan() {
        System.out.println("Мужчина надел галстук");
    }

    @Override
    public void displayInfo() {
        System.out.println("Галстук: размер " + size + " (" + size.getEuroSize() +
                "), цвет " + color + ", цена " + price + " руб.");
    }
}
