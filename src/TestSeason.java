public class TestSeason {
    public static void main(String[] args) {
        Season favorite = Season.SUMMER;
        System.out.println("Мое любимое время года: " + favorite);
        System.out.println("Средняя температура: " + favorite.getAverageTemp());
        System.out.println("Описание: " + favorite.getDescription());

        System.out.println("\n" + "=".repeat(40) + "\n");

        System.out.println("Сообщения о временах года:");
        printSeasonMessage(Season.SUMMER);
        printSeasonMessage(Season.WINTER);
        printSeasonMessage(Season.SPRING);
        printSeasonMessage(Season.AUTUMN);

        System.out.println("\n" + "=".repeat(40) + "\n");

        System.out.println("Все времена года:");
        for (Season season : Season.values()) {
            System.out.println("• " + season +
                    ": средняя температура = " + season.getAverageTemp() +
                    "°C, " + season.getDescription());
        }
    }

    public static void printSeasonMessage(Season season) {
        switch (season) {
            case SUMMER:
                System.out.println("Я люблю лето");
                break;
            case WINTER:
                System.out.println("Я люблю зиму");
                break;
            case SPRING:
                System.out.println("Я люблю весну");
                break;
            case AUTUMN:
                System.out.println("Я люблю осень");
                break;
        }
    }
}