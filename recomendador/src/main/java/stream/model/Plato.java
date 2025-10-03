package stream.model;

public class Plato {
    
    private String name;
    private double price;
    private int calories;
    private Category category;
    private Stand stand;

    public Plato(String name, double price, int calories, Category category, Stand stand) {
        this.name = name;
        this.price = price;
        this.calories = calories;
        this.category = category;
        this.stand = stand;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getCalories() {
        return calories;
    }

    public void setCalories(int calories) {
        this.calories = calories;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public Stand getStand() {
        return stand;
    }

    public void setStand(Stand stand) {
        this.stand = stand;
    }

    @Override
    public String toString() {
        return "Nombre del platillo: " + name +
        "Precio: " + price +
        "Calorias: " + calories +
        " Categoria. " + category +
        "Stand: " + stand;
    }

    

}
