public enum Season {
    WINTER(-15.5, "Холодное время года"),
    SPRING(8.2, "Теплое время года"),
    SUMMER(25.0, "Теплое время года"),
    AUTUMN(5.5, "Холодное время года");

    private final double averageTemp;
    private final String description;

    Season(double averageTemp, String description) {
        this.averageTemp = averageTemp;
        this.description = description;
    }

    public double getAverageTemp() {
        return averageTemp;
    }

    public String getDescription() {
        return description;
    }
}
