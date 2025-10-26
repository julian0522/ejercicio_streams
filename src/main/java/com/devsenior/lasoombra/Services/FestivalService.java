package com.devsenior.lasoombra.Services;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.devsenior.lasoombra.Models.Categoria;
import com.devsenior.lasoombra.Models.Plato;

public class FestivalService {

    private List<Plato> platos;

    public FestivalService(List<Plato> platos) {
        this.platos = platos;
    }

    // Filtrar por presupuesto y categoría
    public List<Plato> recomendarPorPresupuestoYCategoria(double presupuesto, Categoria categoria) {
        return platos.stream()
                .filter(p -> p.getPrecio() <= presupuesto && p.getCategoria() == categoria)
                .sorted(Comparator.comparingDouble(Plato::getPrecio)) // Se ordena ascendentemente por el precio
                .collect(Collectors.toList());
    }

    // Top 3 platos más saludables (menos calorías)
    public List<Plato> top3MasSaludables() {
        return platos.stream()
                .sorted(Comparator.comparingInt(Plato::getCalorias)) // Se ordena ascendentemente por el numero de calorias
                .limit(3)
                .collect(Collectors.toList());
    }

    // Agrupar por categoría
    public Map<Categoria, List<Plato>> agruparPorCategoria() {
        return platos.stream()
                .collect(Collectors.groupingBy(Plato::getCategoria));
    }
}
