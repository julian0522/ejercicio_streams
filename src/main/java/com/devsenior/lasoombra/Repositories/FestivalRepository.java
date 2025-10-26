package com.devsenior.lasoombra.Repositories;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

import com.devsenior.lasoombra.Models.Categoria;
import com.devsenior.lasoombra.Models.Plato;
import com.devsenior.lasoombra.Models.Stand;

public class FestivalRepository {
    private static List<Plato> platos = new ArrayList<>();

    static {
        Stand stand1 = new Stand("Delicias Andinas");
        Stand stand2 = new Stand("Sabor Picante");
        Stand stand3 = new Stand("Veggie Power");
        Stand stand4 = new Stand("Dulce Tentación");
        Stand stand5 = new Stand("Refrescos del Mundo");

        platos.add(new Plato("Arepa Rellena", 8_500, 450, Categoria.TRADICIONAL, stand1));
        platos.add(new Plato("Tacos Mexicanos", 10_000, 550, Categoria.PICANTE, stand2));
        platos.add(new Plato("Ensalada Verde", 6_000, 150, Categoria.VEGANO, stand3));
        platos.add(new Plato("Smoothie Frutas", 5_500, 180, Categoria.BEBIDA, stand5));
        platos.add(new Plato("Brownie", 4_000, 400, Categoria.DULCE, stand4));
        platos.add(new Plato("Gazpacho", 7_000, 200, Categoria.VEGANO, stand3));
        platos.add(new Plato("Empanada", 3_500, 300, Categoria.TRADICIONAL, stand1));
        platos.add(new Plato("Limonada", 2_500, 120, Categoria.BEBIDA, stand5));
        platos.add(new Plato("Helado Artesanal", 4_500, 320, Categoria.DULCE, stand4));
        platos.add(new Plato("Curry Vegetal", 9_000, 250, Categoria.PICANTE, stand2));
    }

    public Plato registrarPlato(Plato plato) {
        platos.add(plato);
        return plato;
    }

    // Cuando usas un Iterator en Java, no existe un “objeto actual” hasta que
    // llamas a next()
    // Iterator tiene un puntero entre elementos, no sobre uno. está leyendo el
    // actual (una vez que se ha movido el cursor).
    public Plato eliminarPlatoConIterator(String nombre) {
        Iterator<Plato> it = platos.iterator();
        while (it.hasNext()) {
            Plato p = it.next();
            if (p.getNombre().equalsIgnoreCase(nombre)) {
                it.remove();
                return p;
            }
        }
        return null;
    }

    public boolean eliminarPlatoConRemoveIf(String nombre) {

        boolean respuesta = platos.removeIf(p -> p.getNombre().equalsIgnoreCase(nombre));
        return respuesta;
    }

    public Optional<Plato> actualizarPlato(Plato plato) {
        for (int i = 0; i < platos.size(); i++) {
            if (platos.get(i).getNombre().equals(plato.getNombre())) {
                platos.set(i, plato); // Reemplazamos el objeto en la lista
                return Optional.of(plato);
            }
        }
        return Optional.empty();
    }

    public Optional<Plato> buscarPlatoPorNombre(String nombre) {
        return platos.stream()
                .filter(p -> p.getNombre().equals(nombre))
                .findFirst();
    }

    public static List<Plato> obtenerPlatos() {
        return platos;
    }
}
