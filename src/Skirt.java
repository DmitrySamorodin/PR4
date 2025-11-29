public class Skirt extends Clothes implements WomenClothing {

    public Skirt(ClothingSize size, double price, String color) {
        super(size, price, color);
    }

    @Override
    public void dressWomen() {
        System.out.println("Женщина надела юбку");
    }

    @Override
    public void displayInfo() {
        System.out.println("Юбка: размер " + size + " (" + size.getEuroSize() +
                "), цвет " + color + ", цена " + price + " руб.");
    }
}
