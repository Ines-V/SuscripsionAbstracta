public class SuscripcionFija extends Suscripcion{
    private double cuotaMensual;

    //constructor
    public SuscripcionFija(String nombreUsuario, double cuotaMensual) {
        super(nombreUsuario);
        setCuotaMensual(cuotaMensual);
    }

    //Getter y Setter
    public double getCuotaMensual() {
        return cuotaMensual;
    }

    public void setCuotaMensual(double cuotaMensual) {
        if (cuotaMensual<0){//Si la cuota es negativa salta error.
            throw new IllegalArgumentException("La cuota no puede ser negativa.");
        }
        this.cuotaMensual = cuotaMensual;
    }

    @Override
    public void mostrarUsuario() {
        super.mostrarUsuario();
        System.out.println("Cuota mensual: " + cuotaMensual);
    }

    @Override
    public String toString() {
        return "SuscripcionFija{" +
                "cuotaMensual=" + cuotaMensual +
                '}';
    }

    @Override
    public double calcularCuotaMensual() {
        return cuotaMensual;
    }
}
