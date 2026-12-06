public class SuscripcionPorUso extends Suscripcion{
    private double gigasConsumidos;
    private double precioPorGiga;

    //Constructor
    public SuscripcionPorUso(String nombreUsuario, double gigasConsumidos, double pregioPorGiga) {
        super(nombreUsuario);
        this.gigasConsumidos = gigasConsumidos;
        this.precioPorGiga = pregioPorGiga;
    }

    //Getter y Setter
    public double getGigasConsumidos() {
        return gigasConsumidos;
    }

    public void setGigasConsumidos(double gigasConsumidos) {
        if (gigasConsumidos<0){
            throw new IllegalArgumentException("Los gigas consumidos no pueden ser negativos.");
        }
        this.gigasConsumidos = gigasConsumidos;
    }

    public double getPrecioPorGiga() {
        return precioPorGiga;
    }

    public void setPrecioPorGiga(double pregioPorGiga) {
        if (precioPorGiga < 0) {
            throw new IllegalArgumentException("El precio por giga no puede ser negativo: " + precioPorGiga);
        }
        this.precioPorGiga = pregioPorGiga;
    }

    @Override
    public void mostrarUsuario() {
        super.mostrarUsuario();
        System.out.println("Gigas consumido: " + gigasConsumidos);
        System.out.println("Precio por Giga: " + precioPorGiga);
    }

    @Override
    public String toString() {
        return "SuscripcionPorUso{" +
                "gigasConsumidos=" + gigasConsumidos +
                ", pregioPorGiga=" + precioPorGiga +
                '}';
    }

    @Override
    public double calcularCuotaMensual() {
        return gigasConsumidos*precioPorGiga;
    }
}
