package Problema1;

import Problema2.Consulta;
import Problema2.Paciente;
import Problema2.Receta;
import Problema2.Sintoma;
import Problema3.Transporte;
import Problema3.Viaje;

import java.time.LocalDate;

public class Prueba {
    public static void main(String[] args) {
        //Composición comp = new Composición("eclipse", "2:30", "Clásica", LocalDate.of(2022, 4, 11));
        //comp.modificarFechaDeEstreno(LocalDate.of(2023, 6, 1));

        // Solicitud s1 = new Solicitud("Leslie Cortez", LocalDate.of(2026, 1, 24), LocalDate.of(2027, 8, 5), "chani");
        //Solicitud s2 = new Solicitud("Juan Pérez", LocalDate.of(2019, 3, 15), LocalDate.of(2025, 5, 28), "icetime");
        // comp.agregarSolicitud(s1);
        //comp.agregarSolicitud(s2);

        //System.out.println(comp);
        //System.out.println("Solicitudes autorizadas:");
        // for (Solicitud s : comp.obtenerListaInterpretes()) {
        // System.out.println("  " + s);}

        //  Transporte camion = new Transporte("vento", "FH16", 25.0f, LocalDate.of(2020, 5, 15));

        //  Viaje viaje1 = new Viaje("Orizaba", "Ciudad de México", "Av. Principal 100",
        //     LocalDate.of(2024, 3, 10), LocalDate.of(2024, 3, 11),
        //  "Electrodomésticos", 12000f);
        //  Viaje viaje2 = new Viaje("Orizaba", "Veracruz", "Calle 5 de Mayo 50",
        //   LocalDate.of(2024, 4, 1), LocalDate.of(2024, 4, 2),
        //"Material de construcción", 8500f);

        // camion.agregarViaje(viaje1);
        //  camion.agregarViaje(viaje2);

        // System.out.println(camion);
        //  System.out.println("Viajes asignados: " + camion.getListaDeviajes().size());

        // Cancelar viaje
        // camion.eliminarviaje(viaje2);
        //  System.out.println("Después de cancelar viaje2: " + camion.getListaDeviajes().size() + " viaje(s)");
        //System.out.println(viaje1);

        Paciente paciente = new Paciente("Ana García", "GAAR900101", LocalDate.of(1990, 1, 1));

        Receta receta = new Receta();
        receta.agregarMedicamento("Paracetamol");
        receta.agregarRecomendacion("Descanso por 3 días");

        Consulta consulta = new Consulta(LocalDate.now(), receta);
        consulta.agregarSintoma(new Sintoma("Dolor de cabeza", 38f, 1.58f, 40f));
        consulta.agregarDiagnostico("Gripa");
        paciente.agregarConsulta(consulta);

        System.out.println(paciente);
        System.out.println("Consultas: " + paciente.obtenerListaConsultas().size());
        System.out.println(consulta);
    }
}