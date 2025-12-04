public class PagoPayPal implements MetodoPago, Reembolsable{
    private String email;
    private String token = "@";

    public PagoPayPal(String email) {
        this.email = email;
    }

    @Override
    public boolean validar() {
        if (email.contains(token)){
            return true;
        }
        return false;
    }

    @Override
    public boolean procesarPago(double monto, String referencia) {
        System.out.println("💳 Pago procesado: $" + monto + " - Ref: " + referencia);
        return true;
    }

    @Override
    public String generarComprobante() {
        return "Comprobante: PAYPAL - " + email + " - TXN-002";
    }

    @Override
    public boolean procesarDevolucion(double monto, String motivo) {
        System.out.println("✓ Devolución procesada: $" + monto);
        System.out.println("Motivo: " + motivo);
        System.out.println("Días permitidos: " + diasParaDevolucion() + " días");
        return true;
    }

    @Override
    public int diasParaDevolucion() {
        return 180;
    }
}
