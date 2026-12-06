public class MainSuscripcion {
    static void main(String[] args) {
        //new Subscription("x");
        //Error: java: java.util.concurrent.Flow.Subscription is abstract; cannot be instantiated
        Suscripcion[] suscripciones = {
                new SuscripcionFija("Pepe", 200),
                new SuscripcionPorUso("Maria", 34, 1),
                new SuscripcionFija("Juan", 50)
        };

        double totalCuotas = 0;

        for (Suscripcion s : suscripciones) {
            s.mostrarUsuario();
            double cuota = s.calcularCuotaMensual();
            System.out.println("Cuota mensual: " + cuota);
            System.out.println("-----");
            totalCuotas += cuota;
        }

        System.out.println("Total cuotas: " + totalCuotas);

        try {
            SuscripcionFija suscripcionMala = new SuscripcionFija("Lucia", -25);
            System.out.println(suscripcionMala);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
