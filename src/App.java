public class App {
    public static void main(String[] args) throws Exception {
        try {
        // Bucle For
        System.out.println("Bucle For");
        int num = 0;
        for (int i = 1; i < 22; i++) {
            System.err.print(num + " ");
            num += 5;
            }
        } catch (NumberFormatException ex) {
            System.out.println("Introduce un número");
        } catch (Exception e){
            System.out.println("Ha ocurrido un error inesperado");
        }
    }
}
