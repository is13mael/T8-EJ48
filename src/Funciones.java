public class Funciones {
    public static int[] concatena(int[] a, int[] b){
        int[] resultado = new int[a.length + b.length];

        for(int i = 0; i < a.length; i++){
            resultado[i] = a[i];
        }

        for(int i = 0; i < b.length; i++){
            resultado[a.length + i] = b[i];
        }

        return resultado;
    }
}
