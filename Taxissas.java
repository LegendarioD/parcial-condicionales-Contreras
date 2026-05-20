import java.util.Scanner;

public class Taxissas {
    public static void main(String[] args) {
        // Instancia de Scanner para capturar entradas del usuario
        Scanner scanner = new Scanner(System.in);
        
        // Solicitamos y capturamos todas las entradas
        System.out.print("Tipo de vehículo (1-3)\n 1. Motocarro\n 2. Automóvil\n 3. Camioneta 4x4\nIngrese opción: ");
        int tipoVehiculo = scanner.nextInt();
        
        System.out.print("Distancia en km: ");
        double kmViaje = scanner.nextDouble();
        
        System.out.print("Hora de inicio (0-23): ");
        int horaViaje = scanner.nextInt();
        
        System.out.print("¿Domingo o festivo? (S/N): ");
        char esDominical = scanner.next().charAt(0);
        
        System.out.print("¿Lluvia fuerte en la vía? (S/N): ");
        char esLluvia = scanner.next().charAt(0);
        
        System.out.print("¿Viaje rural? (S/N): ");
        char esRural = scanner.next().charAt(0);
        
        System.out.print("Tipo de pasajero (1-4): ");
        int tipoPasajero = scanner.nextInt();
        
        System.out.print("Edad del pasajero: ");
        int edadPasajero = scanner.nextInt();
        
        // ===== VALIDACIONES DE ENTRADAS =====
        // Validación del tipo de vehículo
        if (tipoVehiculo < 1 || tipoVehiculo > 3) {
            System.out.println("Tipo de vehículo no válido");
            return;
        }
        
        // Validación de distancia
        if (kmViaje <= 0) {
            System.out.println("Distancia inválida");
            return;
        }
        
        // Validación de hora
        if (horaViaje < 0 || horaViaje > 23) {
            System.out.println("Hora inválida");
            return;
        }
        
        // Validación de respuestas S/N (dominical, lluvia, rural)
        if ((esDominical != 'S' && esDominical != 'N') ||
            (esLluvia != 'S' && esLluvia != 'N') ||
            (esRural != 'S' && esRural != 'N')) {
            System.out.println("Respuesta S/N inválida");
            return;
        }
        
        // Validación del tipo de pasajero
        if (tipoPasajero < 1 || tipoPasajero > 4) {
            System.out.println("Tipo de pasajero no válido");
            return;
        }
        
        // Validación de edad
        if (edadPasajero < 0 || edadPasajero > 120) {
            System.out.println("Edad fuera de rango");
            return;
        }
        
        // ===== DEFINICIÓN DE TARIFAS POR TIPO DE VEHÍCULO =====
        double tarifaPorKm;
        double tarifaMinima;
        String nombreVehiculo;
        
        // Estructura if-else if-else para seleccionar tarifa según vehículo
        if (tipoVehiculo == 1) {
            tarifaPorKm = 1200;
            tarifaMinima = 5000;
            nombreVehiculo = "Motocarro";
        } else if (tipoVehiculo == 2) {
            tarifaPorKm = 2000;
            tarifaMinima = 8000;
            nombreVehiculo = "Automóvil";
        } else {  // tipoVehiculo == 3
            tarifaPorKm = 2800;
            tarifaMinima = 12000;
            nombreVehiculo = "Camioneta 4x4";
        }
        
        // ===== REGLA 1: TARIFA BASE =====
        double subtotal = kmViaje * tarifaPorKm;
        boolean aplicoTarifaMinima = false;
        
        // Estructura condicional anidada: validar si se aplica tarifa mínima
        if (subtotal < tarifaMinima) {
            subtotal = tarifaMinima;
            aplicoTarifaMinima = true;
        }
        
        // ===== REGLA 2: RECARGOS ACUMULABLES =====
        double porcentajeRecargo = 0.0;
        
        // Variable booleana intermedia para condición nocturna
        boolean esNocturna = (horaViaje >= 22 || horaViaje < 5);
        
        if (esNocturna) {
            porcentajeRecargo = porcentajeRecargo + 20;
        }
        
        if (esDominical == 'S') {
            porcentajeRecargo = porcentajeRecargo + 15;
        }
        
        if (esLluvia == 'S') {
            porcentajeRecargo = porcentajeRecargo + 10;
        }
        
        if (esRural == 'S') {
            porcentajeRecargo = porcentajeRecargo + 25;
        }
        
        double valorRecargo = (subtotal * porcentajeRecargo) / 100;
        double conRecargos = subtotal + valorRecargo;
        
        // ===== REGLA 3: DESCUENTO POR TIPO DE PASAJERO =====
        // Validación de inconsistencia: adulto mayor con edad < 60
        if (tipoPasajero == 3 && edadPasajero < 60) {
            System.out.println("Inconsistencia: edad no corresponde a adulto mayor");
            tipoPasajero = 4;  // Se reasigna a pasajero ocasional
        }
        
        double porcentajeDescuento;
        String tipoDescuento;
        
        // Estructura if-else if-else para descuentos por tipo de pasajero
        if (tipoPasajero == 1) {
            porcentajeDescuento = 10;
            tipoDescuento = "Pasajero frecuente";
        } else if (tipoPasajero == 2) {
            porcentajeDescuento = 8;
            tipoDescuento = "Estudiante";
        } else if (tipoPasajero == 3) {
            porcentajeDescuento = 12;
            tipoDescuento = "Adulto mayor";
        } else {  // tipoPasajero == 4
            porcentajeDescuento = 0;
            tipoDescuento = "Ocasional";
        }
        
        double valorDescuento = (conRecargos * porcentajeDescuento) / 100;
        double totalConDescuento = conRecargos - valorDescuento;
        
        // ===== REGLA 4: TARIFA SOLIDARIA MÍNIMA =====
        boolean aplicoTarifaSolidaria = false;
        
        // Condicional anidada: validar tarifa solidaria solo para viajes urbanos
        if (esRural == 'N') {
            if (totalConDescuento < tarifaMinima) {
                totalConDescuento = tarifaMinima;
                aplicoTarifaSolidaria = true;
            }
        }
        
        // ===== EMISIÓN DEL RECIBO =====
        System.out.println("\n========== RECIBO DE VIAJE ==========");
        System.out.println("Vehículo: " + nombreVehiculo);
        System.out.println("Distancia: " + (int)kmViaje + " km");
        System.out.println();
        
        System.out.println("--- TARIFA BASE ---");
        System.out.println("Subtotal (antes de tarifa mínima): $" + (int)(kmViaje * tarifaPorKm));
        System.out.println("Subtotal final: $" + (int)subtotal);
        if (aplicoTarifaMinima) {
            System.out.println("(Aplicada tarifa mínima)");
        }
        System.out.println();
        
        System.out.println("--- RECARGOS ---");
        System.out.println("Porcentaje de recargo: " + (int)porcentajeRecargo + "%");
        System.out.println("Valor del recargo: $" + (int)valorRecargo);
        System.out.println("Subtotal con recargos: $" + (int)conRecargos);
        System.out.println();
        
        System.out.println("--- DESCUENTO ---");
        System.out.println("Tipo de pasajero: " + tipoDescuento);
        System.out.println("Porcentaje de descuento: " + (int)porcentajeDescuento + "%");
        System.out.println("Valor del descuento: $" + (int)valorDescuento);
        System.out.println();
        
        System.out.println("--- TOTAL A PAGAR ---");
        System.out.println("Total final: $" + (int)totalConDescuento);
        if (aplicoTarifaSolidaria) {
            System.out.println("(Se aplicó tarifa solidaria mínima)");
        }
        System.out.println("====================================");
        
        scanner.close();
    }
}
