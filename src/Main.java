public class Main {
    public static void main(String[] args) {
        Hotel h = new Hotel("California", 100, "Sevilla", 4);
        System.out.println(h);
        System.out.println(h.isDesayunoIncluido());
        System.out.println(h.calcularPrecio(5));
        Camping c = new Camping("Gravity Falls", 40, "Málaga", 15, 50, true);
        System.out.println(c);
        System.out.println(c.getCapacidadRestante());
        System.out.println(c.calcularPrecio(2));
    }
}