package com.devsenior.lasoombra;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

import com.devsenior.lasoombra.Models.Categoria;
import com.devsenior.lasoombra.Models.Plato;
import com.devsenior.lasoombra.Repositories.FestivalRepository;
import com.devsenior.lasoombra.Services.FestivalService;

public class Main {
    public static void main(String[] args) {
        // Le pasamos al servivio la lista de platos obtenida desde la base de datos
        FestivalService servicio = new FestivalService(FestivalRepository.obtenerPlatos());
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n FESTIVAL GASTRONÓMICO ");
            System.out.println("1. Recomendar platos por presupuesto y categoría");
            System.out.println("2. Mostrar Top 3 de platos más saludables");
            System.out.println("3. Explorar todos los platos por categoría");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1 -> {
                    System.out.print("Ingresa tu presupuesto disponible: ");
                    double presupuesto = sc.nextDouble();

                    System.out.println("Selecciona una categoría:");
                    for (Categoria c : Categoria.values()) {
                        System.out.println("- " + c);
                    }
                    sc.nextLine(); // limpiar buffer
                    String catStr = sc.nextLine().toUpperCase();

                    try {
                        Categoria categoria = Categoria.valueOf(catStr);
                        List<Plato> recomendados = servicio.recomendarPorPresupuestoYCategoria(presupuesto, categoria);
                        if (recomendados.isEmpty()) {
                            System.out.println(" No hay platos que coincidan con tu búsqueda.");
                        } else {
                            System.out.println("\nPlatos recomendados:");
                            recomendados.forEach(System.out::println);
                        }
                    } catch (IllegalArgumentException e) {
                        System.out.println("Categoría no válida.");
                    }
                }

                case 2 -> {
                    System.out.println("\n Top 3 platos más saludables:");
                    servicio.top3MasSaludables().forEach(System.out::println);
                }

                case 3 -> {
                    System.out.println("\n Platos agrupados por categoría:");
                    Map<Categoria, List<Plato>> agrupados = servicio.agruparPorCategoria();
                    agrupados.forEach((cat, lista) -> {
                        System.out.println("\n" + cat + ":");
                        lista.forEach(System.out::println);
                    });
                }

                case 0 -> System.out.println(" ¡Gracias por visitar el festival!");
                default -> System.out.println("Opción no válida, intenta nuevamente.");
            }

        } while (opcion != 0);

        sc.close();
    }
}