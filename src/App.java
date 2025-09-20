public class App {
    int suma(int n) {
        if (n <= 0) return 0; 
        return n + suma(n - 1); 
    }
    public static void main(String[] args) throws Exception {
        App app = new App();
        int n = 5;
        int resultado = app.suma(n);
        System.out.println("El resultado de la suma de (" + n + ") = 5 + 4 + 3 + 2 + 1 + 0 = " + resultado);
    }

}