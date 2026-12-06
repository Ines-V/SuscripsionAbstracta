public abstract class Suscripcion{
    private String nombreUsuario;

    //Constructor
    public Suscripcion(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    //Getter y setter
    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        if (nombreUsuario == null || nombreUsuario.isBlank()) {
            throw new IllegalArgumentException("El nombre de usuario no puede estar vacío.");
        }
        this.nombreUsuario = nombreUsuario;
    }

    //Metodo abstracto
    public abstract double calcularCuotaMensual();

    //Metodo concreto
    public void mostrarUsuario(){
        System.out.println("Nombre del usuario: "+nombreUsuario);
    }

    //toString()
    @Override
    public String toString() {
        return "Suscripcion{" +
                "nombreUsuario='" + nombreUsuario + '\'' +
                '}';
    }
}
