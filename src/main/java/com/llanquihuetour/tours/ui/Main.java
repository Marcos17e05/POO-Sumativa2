package com.llanquihuetour.tours.ui;

import com.llanquihuetour.tours.data.GestorDatos;
import com.llanquihuetour.tours.model.Tour;
import com.llanquihuetour.tours.service.TourService;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;

public class Main {

    public static void main(String[] args) {
        GestorDatos gestor = new GestorDatos();

        try {
            // Carga dinámica
            gestor.cargarDesdeExcel("tours.xlsx");

            // Pasar la lista al servicio
            TourService servicio = new TourService(gestor.getToursCargados());

            // Mostrar total de registros
            System.out.println("Total de registros: " + servicio.totalRegistros());


            List<Tour> lista = servicio.listarTodos();
            for (Tour tour : lista) {
                System.out.println(tour);
            }
            System.out.println("---------------");
            System.out.println("Tour por busqueda por nombre");

            Optional<Tour> resultadoNombre = servicio.buscarPorNombre("Isla Huar");

            resultadoNombre.ifPresentOrElse(
                    tour -> System.out.println("Encontrado: " + tour),
                    () -> System.out.println("No encontrado")
            );

            System.out.println("---------------");
            List<Tour> resultadoComuna = servicio.filtrarPorComuna("Calbuco");

            if (resultadoComuna.isEmpty()) {
                System.out.println("No se encontraron tours en la comuna Calbuco");
            } else {
                System.out.println("Tours en Calbuco:");
                for (Tour tour : resultadoComuna) {
                    System.out.println(tour);
                }
            }

            System.out.println("---------------");
            List<Tour> toursBaratos = servicio.filtrarPorPrecioMenorA(4000);

            if (toursBaratos.isEmpty()) {
                System.out.println("No hay tours bajo 4000");
            } else {
                System.out.println("Tours menores a 4000:");
                for (Tour tour : toursBaratos){
                    System.out.println(tour);
                }
            }


        } catch (Exception e) {
            System.err.println("Error al cargar excel en LlanquihueTourApp: " + e.getMessage());
        }
    }
}
