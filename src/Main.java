import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        double sumaAprobado = 0;
        double sumaDevuelto = 0;
        System.out.println("=== PROCESAMIENTO DE PAGOS ===");
        System.out.println("\n--- Pago con Tarjeta de Crédito ---");
        PagoTarjeta ptc = new PagoTarjeta("1234567890", 253, LocalDate.of(2030,2,19),"0147258369");
        if (ptc.validar()){
            System.out.println("✓ Validación exitosa");
            ptc.verificarIdentidad("0147258369");
            ptc.esSeguro();
            ptc.procesarPago(250, "TXN-001");
            System.out.println("Comprobante: " + ptc.generarComprobante());

        }

        System.out.println("\n--- Pago con PayPal ---");
        PagoPayPal paypal = new PagoPayPal("joel@gmail.com");
        if (paypal.validar()){
            System.out.println("✓ Validación exitosa");
            paypal.procesarPago(180, "TXN-002");
            System.out.println(paypal.generarComprobante());
        }

        System.out.println("\n--- Pago con Transferencia ---");
        PagoTransferencia ptrans = new PagoTransferencia("1234567890", "pichincha", "3692581470");
        if (ptrans.validar()){
            System.out.println("✓ Validación exitosa");
            ptrans.verificarIdentidad("3692581470");
            ptrans.esSeguro();
            ptrans.procesarPago(500, "TXN-003");
            System.out.println(ptrans.generarComprobante());
        }

        System.out.println("\n=== PROCESAMIENTO DE DEVOLUCIONES ===");
        System.out.println("\n--- Devolución Tarjeta ---");
        ptc.procesarDevolucion(50,"Producto defectuoso");
        System.out.println("\n--- Devolución Transferencia ---");
        System.out.println("✗ Este método de pago no permite devoluciones");

        sumaAprobado = 250 + 180 + 500;
        sumaDevuelto += 50;
        System.out.println("\nTOTAL PROCESADO: $" + sumaAprobado);
        System.out.println("TOTAL DEVUELTO: $" + sumaDevuelto);
        System.out.println("NETO: $" + (sumaAprobado-sumaDevuelto));
    }
}