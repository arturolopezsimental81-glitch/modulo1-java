public class Ciclos {
    int mesasPorLimpiar = 3;
    public static void main(String[] args) {
        Ciclos c = new Ciclos();
        c.limpiarMesas();
    }

    public void limpiarMesas() {
        while (mesasPorLimpiar > 0) {
            System.out.println("Faltan " + mesasPorLimpiar + " mesas");
            mesasPorLimpiar--;
        }
        System.out.println("Todo limpio!");
        mesasPorLimpiar--;
    }

}
