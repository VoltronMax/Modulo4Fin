package stream.datos;

import java.util.Arrays;
import java.util.List;

import stream.model.Category;
import stream.model.Plato;
import stream.model.Stand;

public class DataBaseSimulated {

    public static List<Plato> getPlatos(){
    Stand stand1 = new Stand("Delicias Mexicanas");
    Stand stand2 = new Stand("Sabor Italiano");
    Stand stand3 = new Stand("Comida China");
    Stand stand4 = new Stand("Gourmet Vegano");
    Stand stand5 = new Stand("Parrilla Argentina");

    return Arrays.asList(
    new Plato("Tacos al Pastor", 50.0, 300, Category.PICANTE, stand1),
    new Plato("Mojito", 100.0, 80, Category.BEBIDA, stand2),
    new Plato("Dumplings", 150.0, 280, Category.TRADICIONAL, stand3),
    new Plato("Ensalada de frutas", 80.0, 100, Category.VEGANO, stand4),
    new Plato("Alfajores", 70, 600, Category.DULCE, stand5)
    );
    }
}
