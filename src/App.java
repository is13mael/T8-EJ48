public class App {
    public static void main(String[] args) throws Exception {
        int[] a = {8, 9, 0};
        int[] b = {1, 2, 3};

        int[] c = Funciones.concatena(a, b);

        System.out.print("Resultado: ");
        for(int n : c){
            System.out.print(n + " ");
        }
    }
}
