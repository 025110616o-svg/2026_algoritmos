public class Sentencialf01 {
    public static void main(String[] args) {
        System.out.println("¿Cual es la capitals de Peru?");
        String respuesta = System.console().readLine();

        if (respuesta.equals("lima")) {
            System.out.println("¡la respuesta es correcta!");

        } else {
            System.out.println("¡Vuelve mañana!");

        }

    }
}
