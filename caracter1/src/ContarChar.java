public class ContarChar {

    public static void main(String[] args) {
        System.out.println("Veces que aparece 'o' en 'programacion': " + contar("programacion", 'o'));
        System.out.println("Veces que aparece 'a' en 'aaaa': " + contar("aaaa", 'a'));
        System.out.println("Veces que aparece 'x' en '': " + contar("", 'x'));
    }

    public static int contar(String texto, char objetivo) {
        if (texto == null || texto.isEmpty()) {
            return 0;
        }


        if (texto.charAt(0) == objetivo) {
            return 1 + contar(texto.substring(1), objetivo);
        } else {

            return contar(texto.substring(1), objetivo);
        }
    }
}