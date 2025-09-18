import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Cuenta {
    // --------- Atributos de instancia (según diagrama)
    private String codCuenta = "cta-";              // prefijo; se completa en el ctor
    private double saldo;
    private String nombreCuentaHabiente;
    private String fechaCreacion;
    private int cantDepositosRealizados;
    private int cantRetirosExitososRealizados;

    // --------- Atributo de clase (contador global)
    private static int cantCuentasCreadas = 0;

    // --------- Constructores
    public Cuenta(String pNombreCuentaHabiente, double pSaldo) {
        inicializarComun(pSaldo);
        setNombreCuentaHabiente(pNombreCuentaHabiente);
    }

    public Cuenta(double pSaldo) {
        inicializarComun(pSaldo);
        this.nombreCuentaHabiente = "SIN_NOMBRE";
    }

    // Inicialización común para ambos ctors
    private void inicializarComun(double pSaldo) {
        cantCuentasCreadas++;
        this.codCuenta = "cta-" + cantCuentasCreadas; // cta-1, cta-2, ...
        this.saldo = Math.max(0.0, pSaldo);
        this.fechaCreacion = now();
        this.cantDepositosRealizados = 0;
        this.cantRetirosExitososRealizados = 0;
    }

    private String now() {
        DateFormat f = new SimpleDateFormat("dd/MM/yy HH:mm:ss");
        return f.format(new Date());
    }

    // --------- Setters/Getters solicitados
    public void setNombreCuentaHabiente(String pNombreCuentaHabiente) {
        if (pNombreCuentaHabiente != null && !pNombreCuentaHabiente.trim().isEmpty()) {
            this.nombreCuentaHabiente = pNombreCuentaHabiente.trim();
        }
    }

    public String getCodCuenta() { return codCuenta; }
    public double getSaldo() { return saldo; }

    // --------- Lógica de negocio
    public double depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
            cantDepositosRealizados++;
        }
        return saldo;
    }

    public boolean validarRetiro(double monto) {
        return monto > 0 && monto <= saldo;
    }

    public double retirar(double monto) {
        if (validarRetiro(monto)) {
            saldo -= monto;
            cantRetirosExitososRealizados++;
        }
        return saldo;
    }

    // --------- Miembros de clase
    public static int getCantCuentasCreadas() {
        return cantCuentasCreadas;
    }

    // --------- Representación textual
    public String toString() {
        return "Cuenta{" +
               "codCuenta='" + codCuenta + '\'' +
               ", titular='" + nombreCuentaHabiente + '\'' +
               ", saldo=" + String.format("%.2f", saldo) +
               ", fechaCreacion='" + fechaCreacion + '\'' +
               ", #Depositos=" + cantDepositosRealizados +
               ", #RetirosExitosos=" + cantRetirosExitososRealizados +
               '}';
    }
}
