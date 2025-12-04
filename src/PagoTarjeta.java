import java.time.LocalDate;

public class PagoTarjeta implements MetodoPago, Reembolsable, Verificable{
    private String numeroTarjeta;
    private int cvv;
    private LocalDate fechaExpiracion;
    private String titular;

    public PagoTarjeta(String numeroTarjeta, int cvv, LocalDate fechaExpiracion, String titular) {
        this.numeroTarjeta = numeroTarjeta;
        this.cvv = cvv;
        this.fechaExpiracion = fechaExpiracion;
        this.titular = titular;
    }

    @Override
    public boolean validar() {
        if ((cvv > 100 && cvv < 1000) && fechaExpiracion.isAfter(LocalDate.now())){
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
        String ultimos4 = numeroTarjeta.substring(numeroTarjeta.length() - 4);
        return "Comprobante: TARJETA-xxxx-" + ultimos4 + " - TXN-001";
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
        return 30;
    }

    @Override
    public boolean verificarIdentidad(String documento) {
        if (titular.equals(documento)){
            System.out.println("✓ Identidad verificada: CI " + documento);
            return true;
        }
        return false;
    }

    @Override
    public boolean esSeguro() {
        System.out.println("✓ Método de pago seguro");
        return true;
    }
}
