package stream.service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import stream.datos.DataBaseSimulated;
import stream.model.Category;
import stream.model.Plato;

public class PlatoService {
    private List<Plato>platos;

    public PlatoService(List<Plato>platos){
        this.platos = DataBaseSimulated.getPlatos();
    }

    public List<Plato> filtrarPlatos(double pre, Category cat){
        return platos.stream()
        .filter(plato -> plato.getPrice() <= pre && plato.getCategory() == cat)
        .sorted((p1, p2)-> Double.compare(p1.getPrice(), p2.getPrice()))
        .toList();
    }

    public List<Plato> top3Saludables(){
        return platos.stream()
        .sorted((p1, p2) -> Integer.compare(p1.getCalories(), p2.getCalories()))
        .collect(Collectors.toList());
    }

    public Map<Category, List<Plato>>agruparPorCategoria(){
        return platos.stream()
        .collect(Collectors.groupingBy(Plato::getCategory));
    }


}
