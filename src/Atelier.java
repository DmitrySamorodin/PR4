public class Atelier {

    public void dressWomen(Clothes[] clothes) {
        System.out.println("=== ЖЕНСКАЯ ОДЕЖДА ===");
        for (Clothes item : clothes) {
            if (item instanceof WomenClothing) {
                item.displayInfo();
                ((WomenClothing) item).dressWomen();
                System.out.println("---");
            }
        }
    }

    public void dressMan(Clothes[] clothes) {
        System.out.println("=== МУЖСКАЯ ОДЕЖДА ===");
        for (Clothes item : clothes) {
            if (item instanceof MenClothing) {
                item.displayInfo();
                ((MenClothing) item).dressMan();
                System.out.println("---");
            }
        }
    }
}
