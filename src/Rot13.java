public class Rot13 {

    static char[] minusculas = "abcdefghijklmnopqrstuvwxyzàáèéìíòóùúäëïöüñç".toCharArray();
    static char[] mayusculas = "ABCDEFGHIJKLMNOPQRSTUVWXYZÀÁÈÉÌÍÒÓÙÚÄËÏÖÜÑÇ".toCharArray();

    public static String xifraRot13(String cadena) {
        return rot13(cadena, 13);  
    }

    public static String desxifraRot13(String cadena) {
        return rot13(cadena, -13); 
    }
    private static String rot13(String cadena, int offset) {
        StringBuilder resultado = new StringBuilder();

        for (char c : cadena.toCharArray()) {
            int i;
}
